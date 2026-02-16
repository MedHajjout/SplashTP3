package com.example.myapplication.models;

public class Article {

    private int Id;
    private String Title;
    private String Body;

    public Article(int Id, String Title, String Body) {
        this.Id = Id;
        this.Title = Title;
        this.Body = Body;
    }

    public int getId()
    {
        return Id;
    }

    public String getTitle()
    {
        return Title;
    }

    public String getBody()
    {
        return Body;
    }

    public String getImageUrl()
    {
        return "https://picsum.photos/seed/" + Id + "/200/200";
    }
}
