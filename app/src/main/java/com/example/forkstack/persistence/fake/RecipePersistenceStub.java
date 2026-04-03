package com.example.forkstack.persistence.fake;

import com.example.forkstack.models.Difficulty;
import com.example.forkstack.models.Recipe;
import com.example.forkstack.persistence.RecipePersistence;
import com.example.forkstack.persistence.sqlite.RecipeSortType;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;


public class RecipePersistenceStub implements RecipePersistence{

    //stubbed list of recipes
    private List<Recipe> recipes;


    // Initializer for the stubbed list.
    public RecipePersistenceStub(){
        this.recipes = new ArrayList<>();
    }


    public List<Recipe> getRecipesByUser(String userId){
        List<Recipe> retVal = new ArrayList<>();
       

        for(Recipe i : recipes){
            if(i.getUserId().equals(userId)){
                retVal.add(i);
            }
        }

        return retVal;
    }


    public Recipe insertRecipe(Recipe recipe){
        recipes.add(recipe);
        return recipe;
    }


    public Recipe getRecipeById(String userId, String recipeId){

        for (Recipe currRecipe:recipes) {
            if(currRecipe.getId().equals(recipeId) && currRecipe.getUserId().equals(userId)){
                return currRecipe;
            }
        }
        return null;
    }

    public Recipe updateRecipe(Recipe recipe) {
        for (int i = 0; i < recipes.size(); i++) {
            Recipe currRecipe = recipes.get(i);

            if (currRecipe.getId().equals(recipe.getId()) && currRecipe.getUserId().equals(recipe.getUserId())) {
                recipes.set(i, recipe);
                return recipe;
            }
        }
        return null;
    }



    //recipe deletion via user and recipe id.
    public boolean deleteRecipe(String userID, String recipeID){
        for(int i = 0; i < recipes.size(); i++){
            Recipe currRecipe = recipes.get(i);

            if(userID.equals(currRecipe.getUserId()) && recipeID.equals(currRecipe.getId())){
                recipes.remove(currRecipe);
                return true;
            }
        }


        return false;
    }

    @Override
    public List<Recipe> getRecipes(String userId, Set<String> tags, Difficulty difficulty, RecipeSortType sortOption) {
        return Collections.emptyList();
    }

    @Override
    public List<Recipe> searchRecipes(String userId, String trim) {
        return Collections.emptyList();
    }


}