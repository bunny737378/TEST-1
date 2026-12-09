package defpackage;

import java.util.Random;

/* JADX INFO: loaded from: classes2.dex */
public final class m35 extends ThreadLocal {
    public final /* synthetic */ byte a;

    @Override // java.lang.ThreadLocal
    public final Object initialValue() {
        switch (this.a) {
            case 0:
                return new Random();
            case 1:
                return new char[1024];
            case 2:
                return Boolean.FALSE;
            default:
                return new Random();
        }
    }
}
