package agentic.workflow;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class AgentFileTest {

    @Test
    public void testMovieRecommenderLoadsCorrectly() throws Exception {
        Agent agent = Agent.loadAgent("agent_MovieRecommender.txt");
        assertEquals("MovieRecommender", agent.getName());
        assertEquals(3, agent.getStepCount());
        assertNotNull(agent.findStepByName("recommendMovies"));
    }

    @Test
    public void testWeatherPlannerLoadsCorrectly() throws Exception {
        Agent agent = Agent.loadAgent("agent_WeatherPlanner.txt");
        assertEquals("WeatherPlanner", agent.getName());
        assertEquals(3, agent.getStepCount());
        assertNotNull(agent.findStepByName("checkWeather"));
    }
}