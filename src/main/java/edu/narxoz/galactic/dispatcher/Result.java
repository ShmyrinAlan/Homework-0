package edu.narxoz.galactic.dispatcher;

import java.util.Objects;

public record Result(boolean ok, String reason) {
    public Result{
        if(!(ok || reason.isEmpty()) || (ok && reason.isEmpty())) throw new IllegalStateException();
    }
}
