package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public abstract class m83 {
    public static final o83 a;

    static {
        mp4 mp4Var = mp4.q;
        new o83("multipart", "*", mp4Var);
        new o83("multipart", "mixed", mp4Var);
        new o83("multipart", "alternative", mp4Var);
        new o83("multipart", "related", mp4Var);
        a = new o83("multipart", "form-data", mp4Var);
        new o83("multipart", "signed", mp4Var);
        new o83("multipart", "encrypted", mp4Var);
        new o83("multipart", "byteranges", mp4Var);
    }

    public static o83 a() {
        return a;
    }
}
