package defpackage;

import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public abstract class laa {
    public static final Pattern a = Pattern.compile("(^|.*\\s)datatransport/\\S+ android/($|\\s.*)");

    public static void a(kaa kaaVar) {
        if (!((jaa) kaaVar.v.t).G()) {
            gaa gaaVar = kaaVar.v;
            gaaVar.j();
            ((jaa) gaaVar.t).Q();
        }
        kaaVar.b();
    }
}
