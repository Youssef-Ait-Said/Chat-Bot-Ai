package ma.youssef.chatbot.chatControlleur;

import ma.youssef.chatbot.agents.Agentai;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ChatControlleur {
   private Agentai agentai;
   public ChatControlleur(Agentai agentai) {
       this.agentai = agentai;
   }
//   @GetMapping(value = "/chat",produces = MediaType.TEXT_PLAIN_VALUE)
//    public String chatAgent(String message) {
//       return agentai.chat(message);
//   }

    @GetMapping(value = "/chat", produces = MediaType.TEXT_PLAIN_VALUE)
    public String chatAgent(@RequestParam String message) {
        return agentai.chat(message);
    }
}
