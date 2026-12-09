package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class y2j {
    public final tgd a;
    public final lud b = new lud((byte) 15);

    public y2j(tgd tgdVar) {
        this.a = tgdVar;
    }

    public final Object a(List list, String str, String str2, hs0 hs0Var) {
        StringBuilder sbH = q8k.h("\n        SELECT tmdb_id, media_type, provider_id, provider_name, provider_type\n        FROM watch_providers\n        WHERE country_code = ? AND media_type = ? AND tmdb_id IN (");
        qgl.h(list.size(), sbH);
        sbH.append(")");
        sbH.append("\n");
        sbH.append("        ");
        return leg.M0(hs0Var, new us0(sbH.toString(), str, str2, list, null, (byte) 1), this.a, true, false);
    }
}
