package de.gedoplan.support.aiservice;

import de.gedoplan.support.common.Topic;
import io.quarkus.test.InjectMock;
import io.quarkus.test.junit.QuarkusTest;
import jakarta.inject.Inject;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

@QuarkusTest
class SupportServiceTest {

    @Inject
    SupportService supportService;

    @InjectMock
    SupportAssistant assistant;

    @BeforeEach
    void answers() {
        when(assistant.answerOrderStatus(anyString())).thenReturn("order status");
        when(assistant.answerFaq(anyString())).thenReturn("faq");
    }

    @Test
    void routesOrderQuestionsToOrderStatus() {
        when(assistant.classify(anyString())).thenReturn(Topic.ORDER_STATUS);

        assertThat(supportService.answer("Where is my order 4712?")).isEqualTo("order status");
        verify(assistant, never()).answerFaq(anyString());
    }

    @Test
    void routesGeneralQuestionsToFaq() {
        when(assistant.classify(anyString())).thenReturn(Topic.FAQ);

        assertThat(supportService.answer("How often should I descale my machine?")).isEqualTo("faq");
        verify(assistant, never()).answerOrderStatus(anyString());
    }
}
