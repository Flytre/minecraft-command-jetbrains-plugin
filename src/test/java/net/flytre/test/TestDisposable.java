package net.flytre.test;

import com.intellij.openapi.Disposable;

public final class TestDisposable implements Disposable {
    private volatile boolean disposed;

    public TestDisposable() { }

    @Override
    public void dispose() {
        disposed = true;
    }

    public boolean isDisposed() {
        return disposed;
    }
}
