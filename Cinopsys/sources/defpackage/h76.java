package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class h76 implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ List t;

    public /* synthetic */ h76(List list, byte b) {
        this.q = b;
        this.t = list;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        List list = this.t;
        switch (b) {
            case 0:
                return list;
            default:
                return Integer.valueOf(list.size());
        }
    }
}
