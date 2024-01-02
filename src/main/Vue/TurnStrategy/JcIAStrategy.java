package main.Vue.TurnStrategy;

import main.Modele.Main;
import main.player.HunterStrategy;
import main.player.MonsterStrategy;

public class JcIAStrategy implements TurnStrategy {

    private Main game;
    private String bot;

    public JcIAStrategy(Main game, boolean isMonsterBot) {
        this.game = game;

        if(isMonsterBot){
            this.bot = Main.MONSTER;
        }else {
            this.bot = Main.HUNTER;
        }
        
        System.out.println("J C IA");
    }

    @Override
    public void jouerTour() {
        if(isBotTurn()){
            if(bot.equals(Main.MONSTER)){
                ((MonsterStrategy) game.getMonster()).play(game.getShootedCase());
            }else{
                ((HunterStrategy) game.getHunter()).play();
            }
        }else{ 
            game.getShow().afficherLabyrinthe();
        }
    }

    public boolean isBotTurn(){
        if(game.getTurn().equals(Main.HUNTER) && game.isHunterBot()){
            return true;
        }else if(game.getTurn().equals(Main.MONSTER) && game.isMonsterBot()){
            return true;
        }
        return false;
    }
}
