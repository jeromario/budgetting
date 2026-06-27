package com.jeffersonandrade.budgetting;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.condition.EnabledIfEnvironmentVariable;
import org.springframework.ai.openai.OpenAiAudioSpeechModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.core.io.ClassPathResource;

import java.io.IOException;
import java.nio.file.Files;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@EnabledIfEnvironmentVariable(named = "OPENAI_API_KEY", matches = ".+")
public class OpenAiSpeechModelIT {

    @Autowired
    OpenAiAudioSpeechModel openAiSpeechModel;



    @Test
    void should_produceAudio_when_textIsProvided() throws IOException {

        var response = openAiSpeechModel.call("O valor total de serviço ficou em 80 reais. Posso confirmar o pagamento?");
        assertThat(response).hasSizeGreaterThan(1024);
        var tempFile = Files.createTempFile("Audio_", "mp3");
        Files.write(tempFile, response);
        System.out.println(tempFile.toAbsolutePath());


    }
}
