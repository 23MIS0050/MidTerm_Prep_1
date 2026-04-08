package com.example;
import org.junit.Test;

import com.example.Addition;

import static org.junit.Assert.*;
public class AppTest {
 
    @Test
 public void testAdd() {
 Addition app = new Addition();
 assertEquals(5, app.add(2, 3));
 }
}