package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class zg extends ual {
    public final /* synthetic */ byte g;
    public final /* synthetic */ nw2 h;
    public final /* synthetic */ String i;
    public final /* synthetic */ nal j;

    public /* synthetic */ zg(nw2 nw2Var, String str, nal nalVar, byte b) {
        this.g = b;
        this.h = nw2Var;
        this.i = str;
        this.j = nalVar;
    }

    @Override // defpackage.ual
    public final void P(Object obj, hg hgVar) throws Exception {
        byte b = this.g;
        nal nalVar = this.j;
        String str = this.i;
        nw2 nw2Var = this.h;
        switch (b) {
            case 0:
                LinkedHashMap linkedHashMap = nw2Var.b;
                ArrayList arrayList = nw2Var.d;
                Object obj2 = linkedHashMap.get(str);
                pg pgVar = (pg) nalVar;
                if (obj2 == null) {
                    w46.m("Attempting to launch an unregistered ActivityResultLauncher with contract ", pgVar, " and input ", obj, ". You must ensure the ActivityResultLauncher is registered before calling launch().");
                    return;
                }
                int iIntValue = ((Number) obj2).intValue();
                arrayList.add(str);
                try {
                    nw2Var.b(iIntValue, pgVar, obj, hgVar);
                    return;
                } catch (Exception e) {
                    arrayList.remove(str);
                    throw e;
                }
            default:
                ArrayList arrayList2 = nw2Var.d;
                Object obj3 = nw2Var.b.get(str);
                if (obj3 == null) {
                    w46.m("Attempting to launch an unregistered ActivityResultLauncher with contract ", nalVar, " and input ", obj, ". You must ensure the ActivityResultLauncher is registered before calling launch().");
                    return;
                }
                int iIntValue2 = ((Number) obj3).intValue();
                arrayList2.add(str);
                try {
                    nw2Var.b(iIntValue2, nalVar, obj, hgVar);
                    return;
                } catch (Exception e2) {
                    arrayList2.remove(str);
                    throw e2;
                }
        }
    }

    public final void k0() {
        this.h.e(this.i);
    }
}
