package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public abstract class e0e {
    public static final z1d a;
    public static final z1d b;

    static {
        a2d a2dVar = a2d.t;
        a = new z1d("\\b(?:season|series)\\s*0*(\\d{1,3})\\b", a2dVar);
        b = new z1d("\\bs0*(\\d{1,3})\\b", a2dVar);
    }
}
