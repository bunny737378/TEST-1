package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public abstract class g07 {
    public static final fsc a = new fsc((byte) 7);

    public static final h4a a() {
        fsc fscVar = a;
        h4a h4aVar = (h4a) fscVar.get();
        if (h4aVar != null) {
            return h4aVar;
        }
        h4a h4aVar2 = new h4a(0, new i07[0]);
        fscVar.s(h4aVar2);
        return h4aVar2;
    }
}
