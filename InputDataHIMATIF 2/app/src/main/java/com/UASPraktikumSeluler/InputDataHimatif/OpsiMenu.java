package com.UASPraktikumSeluler.InputDataHimatif;

public class OpsiMenu {
    private String id;
    private String name;
    private int image;
    private String type;

    public OpsiMenu(String id, String name, int image, String type)
    {
        this.id = id;
        this.name = name;
        this.image = image;
        this.type = type;
    }

    // Getters & Setters
    public String getId() { return id; }
    public String getName() { return name; }
    public int getImage() { return image; }
    public String getType() { return type; }

    public void setName(String name) { this.name = name; }
    public void setType(String type) { this.type = type; }

}
