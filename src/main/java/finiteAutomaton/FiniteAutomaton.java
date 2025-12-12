package finiteAutomaton;

public class FiniteAutomaton
{
    public State process(String input)
    {
        State currentState = State.S;

        if (input == null || input.isEmpty())
        {
            return currentState;
        }

        for (char c : input.toCharArray())
        {
            switch (currentState)
            {
                case S:
                    if (c == 'T') currentState = State.T_DETECTED;
                    break;

                case T_DETECTED:
                    if (c == 'E') currentState = State.TE_DETECTED;
                    else currentState = State.S; // Reset
                    break;

                case TE_DETECTED:
                    if (c == 'S') currentState = State.TES_DETECTED;
                    else currentState = State.S; // Reset
                    break;

                case TES_DETECTED:
                    if (c == 'T') currentState = State.F;
                    else currentState = State.S; // Reset
                    break;

                case F:
                    return State.F; // Final loop (*)
            }
        }
        return currentState;
    }
}