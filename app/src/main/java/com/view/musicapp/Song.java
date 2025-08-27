package com.view.musicapp;

public class Song {
    private String title;
    private String artist;
    private int fileResId; // R.raw.sample

    public Song(String title, String artist, int fileResId) {
        this.title = title;
        this.artist = artist;
        this.fileResId = fileResId;
    }

    public String getTitle() { return title; }
    public String getArtist() { return artist; }
    public int getFileResId() { return fileResId; }
}
