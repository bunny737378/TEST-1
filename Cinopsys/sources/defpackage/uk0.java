package defpackage;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public final class uk0 {
    public final AtomicInteger a;

    public uk0(byte b) {
        switch (b) {
            case 1:
                this.a = new AtomicInteger();
                break;
            default:
                this.a = new AtomicInteger(0);
                break;
        }
    }
}
