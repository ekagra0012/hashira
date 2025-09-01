package com.hashira;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;
import java.math.BigInteger;
import java.util.*;

public class PolynomialSolver {

    public static void main(String[] args) throws Exception {
        // Choose file (sample.json or testcase2.json)
        File file = new File("input/sample.json");

        ObjectMapper mapper = new ObjectMapper();
        JsonNode root = mapper.readTree(file);

        int n = root.get("keys").get("n").asInt();
        int k = root.get("keys").get("k").asInt();

        // store roots in map to preserve JSON key order
        TreeMap<Integer, BigInteger> rootMap = new TreeMap<>();
        for (Iterator<String> it = root.fieldNames(); it.hasNext(); ) {
            String key = it.next();
            if (key.equals("keys")) continue;

            JsonNode node = root.get(key);
            int base = Integer.parseInt(node.get("base").asText());
            String value = node.get("value").asText();

            BigInteger decimal = new BigInteger(value, base);
            rootMap.put(Integer.parseInt(key), decimal);
        }

        // select first k roots based on JSON key order
        List<BigInteger> selectedRoots = new ArrayList<>();
        int count = 0;
        for (BigInteger r : rootMap.values()) {
            if (count == k) break;
            selectedRoots.add(r);
            count++;
        }

        List<BigInteger> coeffs = polynomialFromRoots(selectedRoots);

        System.out.println("Roots: " + selectedRoots);
        System.out.println("Polynomial coefficients: " + coeffs);
    }

    private static List<BigInteger> polynomialFromRoots(List<BigInteger> roots) {
        List<BigInteger> coeffs = new ArrayList<>();
        coeffs.add(BigInteger.ONE);

        for (BigInteger r : roots) {
            List<BigInteger> newPoly = new ArrayList<>(Collections.nCopies(coeffs.size() + 1, BigInteger.ZERO));
            for (int i = 0; i < coeffs.size(); i++) {
                newPoly.set(i, newPoly.get(i).add(coeffs.get(i)));
                newPoly.set(i + 1, newPoly.get(i + 1).subtract(coeffs.get(i).multiply(r)));
            }
            coeffs = newPoly;
        }
        return coeffs;
    }
}
