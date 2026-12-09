package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public abstract class wkk {
    public static final skk a = new skk();
    public static final skk b = new skk();

    public static wkk b(wkk wkkVar, wkk wkkVar2) {
        skk skkVar;
        skk skkVar2;
        if (wkkVar == null) {
            return wkkVar2;
        }
        if (wkkVar2 == null || wkkVar == (skkVar = a) || wkkVar2 == (skkVar2 = b)) {
            return wkkVar;
        }
        return (wkkVar2 == skkVar || wkkVar == skkVar2) ? wkkVar2 : new tkk(wkkVar, wkkVar2);
    }

    public void a() {
    }
}
