package com.blazeffect.persons.dao;

import com.blazeffect.persons.excapltion.DAOException;

import java.util.List;

public interface RepositoryDAO<T> {
    // Добавление сущности в таблицу базы данных
    public Long insert(T о) throws DAOException;
    // Редактирование cущности
    public void update(T o) throws DAOException;
    // Удаление сущности
    public void delete(Long Id) throws DAOException;
    // Поиск сущности по Id
    public T findById(Long Id) throws DAOException;
    // Получение списка сущностей
    public List<T> findAll() throws DAOException;
}
