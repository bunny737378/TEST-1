package defpackage;

import java.nio.charset.MalformedInputException;

/* JADX INFO: loaded from: classes.dex */
public abstract class si8 extends MalformedInputException {
    public final String q;

    public si8(String str) {
        super(0);
        this.q = str;
    }

    @Override // java.nio.charset.MalformedInputException, java.lang.Throwable
    public final String getMessage() {
        return this.q;
    }
}
