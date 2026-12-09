package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class k8b implements id7 {
    public final k9e a;

    public k8b() {
        i9e[] i9eVarArr = new i9e[0];
        if (xcg.X0("PaywallComponent")) {
            ds.i("Blank serial names are prohibited");
            throw null;
        }
        lg2 lg2Var = new lg2("PaywallComponent");
        lg2Var.a("type", ocg.b, (12 & 8) == 0);
        this.a = new k9e("PaywallComponent", idg.E, lg2Var.c.size(), ze0.e1(i9eVarArr), lg2Var);
    }

    public static g8b f(tmb tmbVar, pb7 pb7Var, String str) {
        wa7 wa7Var = (wa7) pb7Var.get("fallback");
        if (wa7Var != null) {
            pb7 pb7Var2 = wa7Var instanceof pb7 ? (pb7) wa7Var : null;
            if (pb7Var2 != null) {
                ha7 ha7VarD = tmbVar.d();
                ha7VarD.getClass();
                g8b g8bVar = (g8b) ha7VarD.a(g8b.Companion.serializer(), pb7Var2);
                if (g8bVar != null) {
                    return g8bVar;
                }
            }
        }
        throw new o9e(str);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        Integer numF;
        tmb tmbVar = jv3Var instanceof tmb ? (tmb) jv3Var : null;
        if (tmbVar == null) {
            throw new o9e("Can only deserialize PaywallComponent from JSON, got: " + r1d.a(jv3Var.getClass()));
        }
        pb7 pb7VarG = xa7.g(tmbVar.m());
        wa7 wa7Var = (wa7) pb7VarG.get("type");
        String strD = wa7Var != null ? xa7.h(wa7Var).d() : null;
        if (strD != null) {
            switch (strD.hashCode()) {
                case -2076650431:
                    if (strD.equals("timeline")) {
                        ha7 ha7VarD = tmbVar.d();
                        ha7VarD.getClass();
                        return (g8b) ha7VarD.a(gbh.Companion.serializer(), pb7VarG);
                    }
                    break;
                case -1896978765:
                    if (strD.equals("tab_control")) {
                        ha7 ha7VarD2 = tmbVar.d();
                        ha7VarD2.getClass();
                        return (g8b) ha7VarD2.a(xvg.INSTANCE.serializer(), pb7VarG);
                    }
                    break;
                case -1822017359:
                    if (strD.equals("sticky_footer")) {
                        ha7 ha7VarD3 = tmbVar.d();
                        ha7VarD3.getClass();
                        return (g8b) ha7VarD3.a(z9g.Companion.serializer(), pb7VarG);
                    }
                    break;
                case -1391809488:
                    if (strD.equals("purchase_button")) {
                        ha7 ha7VarD4 = tmbVar.d();
                        ha7VarD4.getClass();
                        return (g8b) ha7VarD4.a(tic.Companion.serializer(), pb7VarG);
                    }
                    break;
                case -1377687758:
                    if (strD.equals("button")) {
                        ha7 ha7VarD5 = tmbVar.d();
                        ha7VarD5.getClass();
                        return (g8b) ha7VarD5.a(pr1.Companion.serializer(), pb7VarG);
                    }
                    break;
                case -1221270899:
                    if (strD.equals("header")) {
                        ha7 ha7VarD6 = tmbVar.d();
                        ha7VarD6.getClass();
                        return (g8b) ha7VarD6.a(ja6.Companion.serializer(), pb7VarG);
                    }
                    break;
                case -807062458:
                    if (strD.equals("package")) {
                        ha7 ha7VarD7 = tmbVar.d();
                        ha7VarD7.getClass();
                        return (g8b) ha7VarD7.a(c1b.Companion.serializer(), pb7VarG);
                    }
                    break;
                case -718398288:
                    if (strD.equals("web_view")) {
                        wa7 wa7Var2 = (wa7) pb7VarG.get("protocol_version");
                        zb7 zb7Var = wa7Var2 instanceof zb7 ? (zb7) wa7Var2 : null;
                        if (zb7Var != null) {
                            zb7 zb7Var2 = zb7Var.f() ? null : zb7Var;
                            if (zb7Var2 != null && (numF = xa7.f(zb7Var2)) != null) {
                                int iIntValue = numF.intValue();
                                if (iIntValue == 1) {
                                    ha7 ha7VarD8 = tmbVar.d();
                                    ha7VarD8.getClass();
                                    return (g8b) ha7VarD8.a(d9j.Companion.serializer(), pb7VarG);
                                }
                                return f(tmbVar, pb7VarG, "No fallback provided for web_view with unsupported protocol_version: " + iIntValue);
                            }
                        }
                        throw new o9e("web_view protocol_version is missing or malformed: " + wa7Var2);
                    }
                    break;
                case -364374390:
                    if (strD.equals("fallback_header")) {
                        return l35.INSTANCE;
                    }
                    break;
                case 2908512:
                    if (strD.equals("carousel")) {
                        ha7 ha7VarD9 = tmbVar.d();
                        ha7VarD9.getClass();
                        return (g8b) ha7VarD9.a(j02.Companion.serializer(), pb7VarG);
                    }
                    break;
                case 3226745:
                    if (strD.equals("icon")) {
                        ha7 ha7VarD10 = tmbVar.d();
                        ha7VarD10.getClass();
                        return (g8b) ha7VarD10.a(js6.Companion.serializer(), pb7VarG);
                    }
                    break;
                case 3552126:
                    if (strD.equals("tabs")) {
                        ha7 ha7VarD11 = tmbVar.d();
                        ha7VarD11.getClass();
                        return (g8b) ha7VarD11.a(nxg.Companion.serializer(), pb7VarG);
                    }
                    break;
                case 3556653:
                    if (strD.equals("text")) {
                        ha7 ha7VarD12 = tmbVar.d();
                        ha7VarD12.getClass();
                        return (g8b) ha7VarD12.a(lzg.Companion.serializer(), pb7VarG);
                    }
                    break;
                case 100313435:
                    if (strD.equals("image")) {
                        ha7 ha7VarD13 = tmbVar.d();
                        ha7VarD13.getClass();
                        return (g8b) ha7VarD13.a(vt6.Companion.serializer(), pb7VarG);
                    }
                    break;
                case 109757064:
                    if (strD.equals("stack")) {
                        ha7 ha7VarD14 = tmbVar.d();
                        ha7VarD14.getClass();
                        return (g8b) ha7VarD14.a(f4g.Companion.serializer(), pb7VarG);
                    }
                    break;
                case 112202875:
                    if (strD.equals("video")) {
                        ha7 ha7VarD15 = tmbVar.d();
                        ha7VarD15.getClass();
                        return (g8b) ha7VarD15.a(lyi.Companion.serializer(), pb7VarG);
                    }
                    break;
                case 318201406:
                    if (strD.equals("tab_control_button")) {
                        ha7 ha7VarD16 = tmbVar.d();
                        ha7VarD16.getClass();
                        return (g8b) ha7VarD16.a(wvg.Companion.serializer(), pb7VarG);
                    }
                    break;
                case 827585120:
                    if (strD.equals("tab_control_toggle")) {
                        ha7 ha7VarD17 = tmbVar.d();
                        ha7VarD17.getClass();
                        return (g8b) ha7VarD17.a(awg.Companion.serializer(), pb7VarG);
                    }
                    break;
                case 1352226353:
                    if (strD.equals("countdown")) {
                        ha7 ha7VarD18 = tmbVar.d();
                        ha7VarD18.getClass();
                        return (g8b) ha7VarD18.a(cd3.Companion.serializer(), pb7VarG);
                    }
                    break;
            }
        }
        return f(tmbVar, pb7VarG, "No fallback provided for unknown type: " + strD);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        ((g8b) obj).getClass();
    }

    @Override // defpackage.id7
    public final i9e e() {
        return this.a;
    }
}
