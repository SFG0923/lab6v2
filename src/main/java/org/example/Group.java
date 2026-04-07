package org.example;
import java.util.*;
public class Group {
    private int id;
    private int[] data;

    public Group(int id, int... data) {
        this.id = id;
        this.data = data != null ? data.clone() : new int[0];
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int[] getData() { return data.clone(); }
    public void setData(int[] data) {
        this.data = data != null ? data.clone() : new int[0];
    }

    public int length() { return data.length; }
}