package defpackage;

import android.content.Intent;
import android.content.IntentSender;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import java.util.ArrayList;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class nw2 {
    public final LinkedHashMap a = new LinkedHashMap();
    public final LinkedHashMap b = new LinkedHashMap();
    public final LinkedHashMap c = new LinkedHashMap();
    public final ArrayList d = new ArrayList();
    public final transient LinkedHashMap e = new LinkedHashMap();
    public final LinkedHashMap f = new LinkedHashMap();
    public final Bundle g = new Bundle();
    public final /* synthetic */ pw2 h;

    public nw2(pw2 pw2Var) {
        this.h = pw2Var;
    }

    public final boolean a(int i, int i2, Intent intent) {
        String str = (String) this.a.get(Integer.valueOf(i));
        if (str == null) {
            return false;
        }
        xg xgVar = (xg) this.e.get(str);
        if ((xgVar != null ? xgVar.a : null) != null) {
            ArrayList arrayList = this.d;
            if (arrayList.contains(str)) {
                xgVar.a.c(xgVar.b.E(intent, i2));
                arrayList.remove(str);
                return true;
            }
        }
        this.f.remove(str);
        this.g.putParcelable(str, new kg(intent, i2));
        return true;
    }

    public final void b(final int i, nal nalVar, Object obj, hg hgVar) {
        Bundle bundleC0;
        final int i2;
        pw2 pw2Var = this.h;
        final mg mgVarU = nalVar.u(pw2Var, obj);
        final byte b = 0;
        if (mgVarU != null) {
            new Handler(Looper.getMainLooper()).post(new Runnable(this) { // from class: mw2
                public final /* synthetic */ nw2 t;

                {
                    this.t = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = b;
                    Object obj2 = mgVarU;
                    int i3 = i;
                    nw2 nw2Var = this.t;
                    switch (b2) {
                        case 0:
                            Object obj3 = ((mg) obj2).a;
                            String str = (String) nw2Var.a.get(Integer.valueOf(i3));
                            if (str != null) {
                                xg xgVar = (xg) nw2Var.e.get(str);
                                if ((xgVar != null ? xgVar.a : null) != null) {
                                    lg lgVar = xgVar.a;
                                    if (nw2Var.d.remove(str)) {
                                        lgVar.c(obj3);
                                    }
                                } else {
                                    nw2Var.g.remove(str);
                                    nw2Var.f.put(str, obj3);
                                }
                            }
                            break;
                        default:
                            nw2Var.a(i3, 0, new Intent().setAction("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST").putExtra("androidx.activity.result.contract.extra.SEND_INTENT_EXCEPTION", (IntentSender.SendIntentException) obj2));
                            break;
                    }
                }
            });
            return;
        }
        Intent intentJ = nalVar.j(pw2Var, obj);
        if (intentJ.getExtras() != null) {
            Bundle extras = intentJ.getExtras();
            extras.getClass();
            if (extras.getClassLoader() == null) {
                intentJ.setExtrasClassLoader(pw2Var.getClassLoader());
            }
        }
        if (intentJ.hasExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE")) {
            bundleC0 = intentJ.getBundleExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
            intentJ.removeExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
        } else {
            bundleC0 = hgVar != null ? hgVar.c0() : null;
        }
        Bundle bundle = bundleC0;
        if ("androidx.activity.result.contract.action.REQUEST_PERMISSIONS".equals(intentJ.getAction())) {
            String[] stringArrayExtra = intentJ.getStringArrayExtra("androidx.activity.result.contract.extra.PERMISSIONS");
            if (stringArrayExtra == null) {
                stringArrayExtra = new String[0];
            }
            df.t(pw2Var, stringArrayExtra, i);
            return;
        }
        if (!"androidx.activity.result.contract.action.INTENT_SENDER_REQUEST".equals(intentJ.getAction())) {
            df.u(pw2Var, intentJ, i, bundle);
            return;
        }
        q57 q57Var = (q57) intentJ.getParcelableExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST");
        try {
            q57Var.getClass();
            i2 = i;
            try {
                df.v(pw2Var, q57Var.d(), i2, q57Var.a(), q57Var.b(), q57Var.c(), bundle);
            } catch (IntentSender.SendIntentException e) {
                e = e;
                final IntentSender.SendIntentException sendIntentException = e;
                final byte b2 = 1;
                new Handler(Looper.getMainLooper()).post(new Runnable(this) { // from class: mw2
                    public final /* synthetic */ nw2 t;

                    {
                        this.t = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        Object obj2 = sendIntentException;
                        int i3 = i2;
                        nw2 nw2Var = this.t;
                        switch (b3) {
                            case 0:
                                Object obj3 = ((mg) obj2).a;
                                String str = (String) nw2Var.a.get(Integer.valueOf(i3));
                                if (str != null) {
                                    xg xgVar = (xg) nw2Var.e.get(str);
                                    if ((xgVar != null ? xgVar.a : null) != null) {
                                        lg lgVar = xgVar.a;
                                        if (nw2Var.d.remove(str)) {
                                            lgVar.c(obj3);
                                        }
                                    } else {
                                        nw2Var.g.remove(str);
                                        nw2Var.f.put(str, obj3);
                                    }
                                }
                                break;
                            default:
                                nw2Var.a(i3, 0, new Intent().setAction("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST").putExtra("androidx.activity.result.contract.extra.SEND_INTENT_EXCEPTION", (IntentSender.SendIntentException) obj2));
                                break;
                        }
                    }
                });
            }
        } catch (IntentSender.SendIntentException e2) {
            e = e2;
            i2 = i;
        }
    }

    public final zg c(String str, nal nalVar, lg lgVar) {
        str.getClass();
        d(str);
        this.e.put(str, new xg(lgVar, nalVar));
        LinkedHashMap linkedHashMap = this.f;
        if (linkedHashMap.containsKey(str)) {
            Object obj = linkedHashMap.get(str);
            linkedHashMap.remove(str);
            lgVar.c(obj);
        }
        Bundle bundle = this.g;
        kg kgVar = (kg) bv3.y(bundle, str, kg.class);
        if (kgVar != null) {
            bundle.remove(str);
            lgVar.c(nalVar.E(kgVar.t, kgVar.q));
        }
        return new zg(this, str, nalVar, (byte) 1);
    }

    public final void d(String str) {
        LinkedHashMap linkedHashMap = this.b;
        if (((Integer) linkedHashMap.get(str)) != null) {
            return;
        }
        wg wgVar = new wg((byte) 0);
        for (Number number : new s53(new uv5(wgVar, new iqd((Object) wgVar, (byte) 4)))) {
            Integer numValueOf = Integer.valueOf(number.intValue());
            LinkedHashMap linkedHashMap2 = this.a;
            if (!linkedHashMap2.containsKey(numValueOf)) {
                int iIntValue = number.intValue();
                linkedHashMap2.put(Integer.valueOf(iIntValue), str);
                linkedHashMap.put(str, Integer.valueOf(iIntValue));
                return;
            }
        }
        vbd.m("Sequence contains no element matching the predicate.");
    }

    public final void e(String str) {
        Integer num;
        str.getClass();
        if (!this.d.contains(str) && (num = (Integer) this.b.remove(str)) != null) {
            this.a.remove(num);
        }
        this.e.remove(str);
        LinkedHashMap linkedHashMap = this.f;
        if (linkedHashMap.containsKey(str)) {
            StringBuilder sbU = lra.u("Dropping pending result for request ", str, ": ");
            sbU.append(linkedHashMap.get(str));
            Log.w("ActivityResultRegistry", sbU.toString());
            linkedHashMap.remove(str);
        }
        Bundle bundle = this.g;
        if (bundle.containsKey(str)) {
            Log.w("ActivityResultRegistry", "Dropping pending result for request " + str + ": " + ((kg) bv3.y(bundle, str, kg.class)));
            bundle.remove(str);
        }
        LinkedHashMap linkedHashMap2 = this.c;
        yg ygVar = (yg) linkedHashMap2.get(str);
        if (ygVar != null) {
            ArrayList arrayList = ygVar.b;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ygVar.a.f((ls7) obj);
            }
            arrayList.clear();
            linkedHashMap2.remove(str);
        }
    }
}
