package dao;

import java.util.List;

public interface Repository<T> {
    int add(T role);//ajouter un objet en base
    List<T> getAll();//recuperer tous les objets
    T getById(int id);//recuperer un objet par son id
    int update(T role);//modifier un objet existant
    int delete(int id);//supprimer par id
}