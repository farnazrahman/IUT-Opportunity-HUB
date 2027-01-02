package com.iut.hub.interfaces;

import java.util.List;

public interface Searchable<T>{
    List<T> searchByKeyword(String keyword);
    List<T> filterBySkill(String skill);
}
