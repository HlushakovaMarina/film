package by.ilyushenko.film.config;

import by.ilyushenko.film.bot.SimpleTelegramBot;
import jakarta.annotation.PostConstruct;
import org.springframework.context.annotation.Configuration;
import org.telegram.telegrambots.meta.TelegramBotsApi;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;
import org.telegram.telegrambots.updatesreceivers.DefaultBotSession;

@Configuration
public class TelegramBotConfig {
    private final SimpleTelegramBot bot;

    public TelegramBotConfig(SimpleTelegramBot bot) {
        this.bot = bot;
    }

    @PostConstruct
    public void registerBot(){
        try {
            TelegramBotsApi botsApi = new TelegramBotsApi(DefaultBotSession.class);
            botsApi.registerBot(bot);
            System.out.println("The Telegram bot has been successfully registered.");
        }catch (TelegramApiException e){
            System.out.println("Error registering bot: " + e.getMessage());
        }
    }
}
