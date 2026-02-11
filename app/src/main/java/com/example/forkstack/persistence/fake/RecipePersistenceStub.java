package com.example.forkstack.persistence.fake;

import com.example.forkstack.R;
import com.example.forkstack.models.Ingredient;
import com.example.forkstack.models.InstructionStep;
import com.example.forkstack.models.Recipe;
import com.example.forkstack.models.TimedInstructionStep;
import com.example.forkstack.persistence.RecipePersistence;

import java.util.ArrayList;
import java.util.List;


public class RecipePersistenceStub implements RecipePersistence{

    //stubbed list of recipes
    private List<Recipe> recipes;
    private int nextId = 1;


    // Initializer for the stubbed list.
    public RecipePersistenceStub(){
        this.recipes = new ArrayList<>();
    }

    /**
     * retrieves every single recipe associated with a userID
     *
     * @param userId the userID to conduct the recipe search with.
     * @return a list of recipes connected to the given userId
     */
    public List<Recipe> getRecipesByUser(String userId){
        List<Recipe> retVal = new ArrayList<>();
       

        for(Recipe i : recipes){
            if(i.getUserId().equals(userId)){
                retVal.add(i);
            }
        }

        return retVal;
    }


    /**
     * inserts a recipe into the stubbed data base list with a recipe ID.
     *
     * @param recipe the given recipe to be inserted into the stubbed list
     * @return the recipe that was just inserted.
     */
    public Recipe insertRecipe(Recipe recipe){
        recipe.setId(nextId++);
        recipes.add(recipe);
        return recipe;
    }


    /**
     * retrieves a recipe by oth userID and recipeID
     *
     * @param userId the searched recipes associated userID
     * @param recipeId the searched recipes associated recipeID
     * @return null if no recipe was found, a Recipe if the userID and recipeID yielded a match in the
     * stubbed database
     */
    public Recipe getRecipeById(String userId, int recipeId){

        for (Recipe currRecipe:recipes) {
            if(currRecipe.getId() == recipeId && currRecipe.getUserId().equals(userId)){
                return currRecipe;
            }
        }
        return null;
    }

    /**
     * updates a recipe in the stubbed database.
     *
     * @param recipe the recipe object we wish to update in the database
     * @return null if the recipe was not found in the database, returns the updated recipe if it
     * was infact found.
     */
    public Recipe updateRecipe(Recipe recipe) {
        for (int i = 0; i < recipes.size(); i++) {
            Recipe currRecipe = recipes.get(i);

            if (currRecipe.getId() == recipe.getId() && currRecipe.getUserId().equals(recipe.getUserId())) {
                recipes.set(i, recipe);
                return recipe;
            }
        }
        return null;
    }


    /**
     * deletes a recipe from the stubbed database, based upon a recipes userID and recipeID
     *
     * @param userID userID of the recipe to delete
     * @param recipeID recipeID of the recipe to delete
     * @return true if the recipe was deleted succesfully, false if no recipe was found.
     */
    public boolean deleteRecipe(String userID, int recipeID){
        for(int i = 0; i < recipes.size(); i++){
            Recipe currRecipe = recipes.get(i);

            if(userID.equals(currRecipe.getUserId()) && recipeID == currRecipe.getId()){
                recipes.remove(currRecipe);
                return true;
            }
        }


        return false;
    }



}