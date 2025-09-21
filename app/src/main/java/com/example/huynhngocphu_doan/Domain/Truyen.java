package com.example.huynhngocphu_doan.Domain;

import java.io.Serializable;

public class Truyen implements Serializable {
    private String storyCate;
    private String storyTitle;
    private String img;
    private Boolean truyenHot;
    private String Description;
    private String storyID;
    public Truyen() {

    }

    @Override
    public String toString() {
        return storyTitle;
    }

    public String getStoryCate() {
        return storyCate;
    }

    public void setStoryCate(String storyCate) {
        this.storyCate = storyCate;
    }

    public String getStoryTitle() {
        return storyTitle;
    }

    public void setStoryTitle(String storyTitle) {
        this.storyTitle = storyTitle;
    }

    public String getImg() {
        return img;
    }

    public void setImg(String img) {
        this.img = img;
    }

    public Boolean getTruyenHot() {
        return truyenHot;
    }
    public void setTruyenHot(Boolean truyenHot) {
        this.truyenHot = truyenHot;
    }

    public String getDescription() {
        return Description;
    }

    public void setDescription(String description) {
        Description = description;
    }

    public String getStoryID() {
        return storyID;
    }

    public void setStoryID(String storyID) {
        this.storyID = storyID;
    }
}
