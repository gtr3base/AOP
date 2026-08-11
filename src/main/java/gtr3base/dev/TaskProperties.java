package gtr3base.dev;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class TaskProperties {
    @Value("#{'${list.values}'.split(',')}")
    private List<String> values;

    @Override
    public String toString() {
        return "TaskProperties{" +
                "values=" + values +
                '}';
    }
}

