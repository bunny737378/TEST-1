package defpackage;

import java.util.Locale;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public final class tae {
    public final sah a;
    public final gwi b;

    public tae(sah sahVar, gwi gwiVar) {
        sahVar.getClass();
        gwiVar.getClass();
        this.a = sahVar;
        this.b = gwiVar;
    }

    public final lae a(lae laeVar) {
        String str;
        this.b.getClass();
        UUID uuidRandomUUID = UUID.randomUUID();
        uuidRandomUUID.getClass();
        String string = uuidRandomUUID.toString();
        string.getClass();
        String lowerCase = edg.B0(string, "-", "", false).toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        String str2 = (laeVar == null || (str = laeVar.b) == null) ? lowerCase : str;
        int i = laeVar != null ? laeVar.c + 1 : 0;
        this.a.getClass();
        return new lae(i, sah.a().b, lowerCase, str2);
    }
}
