package defpackage;

import java.util.UUID;

/* JADX INFO: loaded from: classes3.dex */
public final class wli implements id7 {
    public static final wli a = new wli();
    public static final crb b = zsk.e("UUID", zqb.M);

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        UUID uuidFromString = UUID.fromString(jv3Var.u());
        uuidFromString.getClass();
        return uuidFromString;
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        UUID uuid = (UUID) obj;
        uuid.getClass();
        String string = uuid.toString();
        string.getClass();
        yp4Var.D(string);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return b;
    }
}
