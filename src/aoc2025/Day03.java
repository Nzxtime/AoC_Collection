package aoc2025;

import misc.FileReader;
import misc.Helper;

import java.io.IOException;
import java.util.*;

public class Day03 {
    public static void main(String[] args) throws IOException {
        System.out.println(problem1("resources/2025/2025_03.txt"));
    }

    private static int problem1(String filename) throws IOException {
        List<List<Integer>> inputs = FileReader.getInputAsIntegerLists(filename);
        List<PowerBank> powerBanks = new ArrayList<>();

        for (List<Integer> input : inputs) {
            PowerBank powerBank = new PowerBank(input);
            powerBanks.add(powerBank);
        }

        return powerBanks.stream().mapToInt(PowerBank::getBatteryJolts).sum();
    }

    private static class PowerBank {
        List<Integer> powerBank;
        Map<Integer, Long> occurances;

        public PowerBank(List<Integer> powerBank) {
            this.powerBank = powerBank;
            this.occurances = Helper.generateIntegerMapFromList(this.powerBank);
        }

        public List<Integer> getFirstCandidates() {
            return powerBank.subList(0, powerBank.size() - 1);
        }

        public int[] getMaxFirstDigit(int start) {
            List<Integer> firstCandidates = getFirstCandidates();
            int index = start;
            int max = firstCandidates.get(start);
            for (int i = start; i < firstCandidates.size(); i++) {
                if (firstCandidates.get(i) > max) {
                    index = i;
                    max = firstCandidates.get(i);
                }
            }
            return new int[]{index, max};
        }

        public int[] getMaxSecondDigit(int start) {
            int index = start;
            int max = this.powerBank.get(start);
            for (int i = start; i < this.powerBank.size(); i++) {
                if (this.powerBank.get(i) > max) {
                    index = i;
                    max = this.powerBank.get(i);
                }
            }
            return new int[]{index, max};
        }

        public int getBatteryJolts() {
            int[] batteries = getBatteryPack();
            return 10 * batteries[0] + batteries[1];
        }

        public int[] getBatteryPack() {
            int[] firstBattery = getMaxFirstDigit(0);
            int[] secondBattery = getMaxSecondDigit(firstBattery[0] + 1);
            return new int[]{firstBattery[1], secondBattery[1]};
        }

        @Override
        public String toString() {
            return String.format("PowerBank{powerBank=%s, occurances=%s}", powerBank, occurances);
        }
    }
}
