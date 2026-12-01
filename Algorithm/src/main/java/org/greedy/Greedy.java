package org.greedy;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

public class Greedy {
    public static void main(String[] args) {
        //创建广播电台及其所能覆盖的城市集合
        HashMap<String, HashSet<String>> broadcasts = new HashMap<>();
        HashSet<String> spaces1 = new HashSet<>();
        spaces1.add("北京");
        spaces1.add("上海");
        spaces1.add("天津");
        HashSet<String> spaces2 = new HashSet<>();
        spaces2.add("北京");
        spaces2.add("广州");
        spaces2.add("深圳");
        HashSet<String> spaces3 = new HashSet<>();
        spaces3.add("成都");
        spaces3.add("上海");
        spaces3.add("杭州");
        HashSet<String> spaces4 = new HashSet<>();
        spaces4.add("上海");
        spaces4.add("天津");
        HashSet<String> spaces5 = new HashSet<>();
        spaces5.add("杭州");
        spaces5.add("大连");
        broadcasts.put("k1",spaces1);
        broadcasts.put("k2",spaces2);
        broadcasts.put("k3",spaces3);
        broadcasts.put("k4",spaces4);
        broadcasts.put("k5",spaces5);
        HashSet<String> allSpaces = new HashSet<>();
        allSpaces.add("北京");
        allSpaces.add("上海");
        allSpaces.add("天津");
        allSpaces.add("广州");
        allSpaces.add("深圳");
        allSpaces.add("成都");
        allSpaces.add("杭州");
        allSpaces.add("大连");
        // 创建 List 存放选择的电台集合
        ArrayList<String> selects = new ArrayList<>();
        // 创建一个集合，存放当前选择电台所覆盖地区和还未覆盖到地区的交集
        HashSet<String> tempSet = new HashSet<>();
        // 定义maxKey，用来表示当前遍历时所能覆盖最多地区的电台对应的key
        String maxKey = null;

        while (!allSpaces.isEmpty()){
            maxKey = null;
            for (Map.Entry<String, HashSet<String>> entry : broadcasts.entrySet()) {
                tempSet.clear();
                String key = entry.getKey();
                HashSet<String> value = entry.getValue();
                tempSet.addAll(value);
                tempSet.retainAll(allSpaces);
                if (!tempSet.isEmpty() && (maxKey == null || tempSet.size() > broadcasts.get(maxKey).size())){
                    maxKey = key;
                }
            }
            if (maxKey != null){
                selects.add(maxKey);
                allSpaces.removeAll(broadcasts.get(maxKey));
            }
        }

    }
}
