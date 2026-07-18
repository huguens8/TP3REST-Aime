package org.example.tp3restaime.llm;


import dev.langchain4j.service.SystemMessage;

public interface GuideTouristique {
    @SystemMessage("""
            Tu es un expert en guide touristique. reponds  en JSON en respectant exactement ce format sans utiliser d'annotation markdown:
            {
              "ville_ou_pays": "nom de la ville ou du pays",
              "endroits_a_visiter": ["endroit 1", "endroit 2"],
              "prix_moyen_repas": "<prix> <devise du pays>"
            }
            """)
    public String chat(String question);
}
