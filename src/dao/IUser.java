package dao;


import entites.User;

import java.util.List;

public interface IUser extends Repository<User>{
    List<User> getUsersByRole(String role);
}