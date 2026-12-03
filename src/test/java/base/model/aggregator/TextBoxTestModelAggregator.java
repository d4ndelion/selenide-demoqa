package base.model.aggregator;

import base.model.TextBoxTestModel;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.extension.ParameterContext;
import org.junit.jupiter.params.aggregator.ArgumentsAccessor;
import org.junit.jupiter.params.aggregator.ArgumentsAggregator;

public class TextBoxTestModelAggregator implements ArgumentsAggregator {

    @Override
    public @Nullable TextBoxTestModel aggregateArguments(ArgumentsAccessor accessor, @NonNull ParameterContext context) {
        return new TextBoxTestModel(
                accessor.getString(1),
                accessor.getString(2),
                accessor.getString(3),
                accessor.getString(4)
        );
    }
}
