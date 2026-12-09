package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class wb6 implements jd4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s9g b;
    public final /* synthetic */ Object c;

    public /* synthetic */ wb6(s9g s9gVar, Object obj, byte b) {
        this.a = b;
        this.b = s9gVar;
        this.c = obj;
    }

    @Override // defpackage.jd4
    public final void a() {
        byte b = this.a;
        Object obj = this.c;
        s9g s9gVar = this.b;
        switch (b) {
            case 0:
                s9gVar.getClass();
                obj.getClass();
                if (s9gVar.a == obj) {
                    s9gVar.a = null;
                    s9gVar.b.setValue(null);
                }
                break;
            default:
                s9gVar.getClass();
                obj.getClass();
                if (s9gVar.a == obj) {
                    s9gVar.a = null;
                    s9gVar.b.setValue(null);
                }
                break;
        }
    }
}
