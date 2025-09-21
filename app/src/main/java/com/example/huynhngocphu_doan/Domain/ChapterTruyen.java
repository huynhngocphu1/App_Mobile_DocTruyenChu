package com.example.huynhngocphu_doan.Domain;

import java.io.Serializable;

public class ChapterTruyen implements Serializable {
    private String Chapter;
    private String ChapterBody;
    private String ChapterTitle;

    public ChapterTruyen() {
    }

    public String getChapter() {
        return Chapter;
    }

    public void setChapter(String chapter) {
        Chapter = chapter;
    }

    public String getChapterBody() {
        return ChapterBody;
    }

    public void setChapterBody(String chapterBody) {
        ChapterBody = chapterBody;
    }

    public String getChapterTitle() {
        return ChapterTitle;
    }

    public void setChapterTitle(String chapterTitle) {
        ChapterTitle = chapterTitle;
    }
}
