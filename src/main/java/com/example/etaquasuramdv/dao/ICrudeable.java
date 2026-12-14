package com.example.etaquasuramdv.dao;

import java.sql.SQLException;
import java.util.List;

public interface ICrudeable<T> {


    public void create (T t) throws SQLException;
    public void update (T t) throws SQLException;
    public void delete (T t) throws  SQLException;
    public List<T> list () throws SQLException;

}
