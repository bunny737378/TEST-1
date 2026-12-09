package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class akc {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ vx b;

    public /* synthetic */ akc(boolean z, vx vxVar) {
        this.a = z;
        this.b = vxVar;
    }

    public final j33 a(l4d l4dVar) {
        qcb qcbVarD;
        Map map;
        l4dVar.getClass();
        if (!this.a || (qcbVarD = this.b.d()) == null || (map = qcbVarD.e) == null) {
            return null;
        }
        return (j33) map.get(l4dVar.a());
    }
}
