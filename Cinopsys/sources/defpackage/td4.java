package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public final class td4 implements b9e {
    public final /* synthetic */ byte a;
    public final b9e b;
    public final gt5 c;

    public /* synthetic */ td4(b9e b9eVar, gt5 gt5Var, byte b) {
        this.a = b;
        this.b = b9eVar;
        this.c = gt5Var;
    }

    @Override // defpackage.b9e
    public final Iterator iterator() {
        switch (this.a) {
            case 0:
                return new sd4(this.b.iterator(), this.c);
            default:
                return new qxg(this);
        }
    }
}
