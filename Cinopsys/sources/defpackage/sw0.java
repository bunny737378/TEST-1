package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class sw0 implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ rg5[] t;

    public /* synthetic */ sw0(rg5[] rg5VarArr, byte b) {
        this.q = b;
        this.t = rg5VarArr;
    }

    @Override // defpackage.et5
    public final Object b() {
        switch (this.q) {
            case 0:
                return new String[this.t.length];
            case 1:
                return new k3b[this.t.length];
            case 2:
                return new Object[this.t.length];
            case 3:
                return new List[this.t.length];
            case 4:
                return new List[this.t.length];
            case 5:
                return new t2e[this.t.length];
            case 6:
                return new wv0[this.t.length];
            case 7:
                return new List[this.t.length];
            case 8:
                return new List[this.t.length];
            default:
                return new List[this.t.length];
        }
    }
}
