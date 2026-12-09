package defpackage;

import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes2.dex */
public abstract class n98 {
    public static final z1d a = new z1d("cinopsys_backup_[0-9]{14}(-[0-9]+)?\\.json\\.gz");

    static {
        Pattern.compile("\\.cinopsys_backup_tmp_[0-9A-Fa-f]{8}-[0-9A-Fa-f]{4}-[0-9A-Fa-f]{4}-[0-9A-Fa-f]{4}-[0-9A-Fa-f]{12}").getClass();
    }

    public static boolean a(String str) {
        return a.e(str);
    }

    public static boolean b(sc2 sc2Var) {
        sc2Var.getClass();
        return ez1.D(sc2Var) == 0 && sc2Var.h == null;
    }
}
