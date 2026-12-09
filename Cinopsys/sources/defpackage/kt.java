package defpackage;

import android.app.Notification;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class kt {
    public static final boolean a(b5 b5Var, d8e d8eVar) {
        CharSequence charSequenceE = b5Var.e();
        if (charSequenceE != null && charSequenceE.length() != 0) {
            return true;
        }
        w7e w7eVar = d8eVar.d;
        y3a y3aVar = w7eVar.q;
        return w7eVar.q.c(i8e.H) || y3aVar.c(u7e.a) || y3aVar.c(i8e.U);
    }

    public static void b(Notification.Action.Builder builder, int i) {
        builder.setEmphasisHint(i);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0031  */
    /* JADX WARN: Code duplicated, block: B:42:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:50:0x00df  */
    /* JADX WARN: Code duplicated, block: B:52:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:55:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:56:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:58:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:60:0x00ff  */
    public static final void c(d8e d8eVar, AccessibilityNodeInfo accessibilityNodeInfo) {
        Integer numValueOf;
        Integer numValueOf2;
        Object objG;
        wm2 wm2Var;
        wl2 wl2Var;
        long j;
        b40 b40Var;
        Object obj;
        f2g f2gVar;
        ci7 ci7Var = d8eVar.c;
        w7e w7eVar = d8eVar.d;
        y3a y3aVar = w7eVar.q;
        gt gtVar = ci7Var.G;
        Integer numValueOf3 = null;
        if (gtVar == null) {
            gtVar = null;
        }
        if (gtVar == null) {
            return;
        }
        AccessibilityNodeInfo.ExtraRenderingInfo.Builder builder = new AccessibilityNodeInfo.ExtraRenderingInfo.Builder();
        u4h u4hVarY = ick.Y(w7eVar);
        if (u4hVarY != null) {
            long jC = u4hVarY.a.b.c();
            if (jC != 16) {
                numValueOf = Integer.valueOf(rn3.Y(jC));
            } else {
                numValueOf = null;
            }
        } else {
            numValueOf = null;
        }
        if (numValueOf != null) {
            builder.setTextColor(numValueOf.intValue());
        }
        Object objG2 = y3aVar.g(i8e.D);
        if (objG2 == null) {
            objG2 = null;
        }
        List list = (List) objG2;
        if (list == null || (b40Var = (b40) ql2.M0(list)) == null) {
            numValueOf2 = null;
        } else {
            List listA = b40Var.a(b40Var.t.length());
            ArrayList arrayList = new ArrayList(listA.size());
            int size = listA.size();
            int i = 0;
            for (int i2 = 0; i2 < size; i2++) {
                a5h a5hVarB = ((pv7) ((a40) listA.get(i2)).a).b();
                wl2 wl2Var2 = (a5hVarB == null || (f2gVar = a5hVarB.a) == null) ? null : new wl2(f2gVar.b.b());
                if (wl2Var2 != null) {
                    arrayList.add(wl2Var2);
                }
            }
            int size2 = arrayList.size();
            while (true) {
                if (i >= size2) {
                    obj = null;
                    break;
                }
                obj = arrayList.get(i);
                if (((wl2) obj).a != 16) {
                    break;
                } else {
                    i++;
                }
            }
            wl2 wl2Var3 = (wl2) obj;
            if (wl2Var3 != null) {
                numValueOf2 = Integer.valueOf(rn3.Y(wl2Var3.a));
            } else {
                numValueOf2 = null;
            }
        }
        if (numValueOf2 != null) {
            builder.setLinkTextColor(numValueOf2.intValue());
        }
        u4h u4hVarY2 = ick.Y(w7eVar);
        if (u4hVarY2 != null) {
            long j2 = u4hVarY2.a.b.a.m;
            if (j2 != 16) {
                numValueOf3 = Integer.valueOf(rn3.Y(j2));
            } else {
                objG = y3aVar.g(i8e.U);
                if (objG == null) {
                    objG = null;
                }
                wm2Var = (wm2) objG;
                if (wm2Var != null) {
                    wl2Var = new wl2(wm2Var.a());
                } else {
                    wl2Var = null;
                }
                if (wl2Var != null) {
                    j = wl2Var.a;
                    if (j != 16) {
                        numValueOf3 = Integer.valueOf(rn3.Y(j));
                    }
                }
            }
        } else {
            objG = y3aVar.g(i8e.U);
            if (objG == null) {
                objG = null;
            }
            wm2Var = (wm2) objG;
            if (wm2Var != null) {
                wl2Var = new wl2(wm2Var.a());
            } else {
                wl2Var = null;
            }
            if (wl2Var != null) {
                j = wl2Var.a;
                if (j != 16) {
                    numValueOf3 = Integer.valueOf(rn3.Y(j));
                }
            }
        }
        if (numValueOf3 != null) {
            builder.setBackgroundColor(numValueOf3.intValue());
        }
        accessibilityNodeInfo.setExtraRenderingInfo(builder.build());
    }

    public static final void d(d8e d8eVar, AccessibilityEvent accessibilityEvent) {
        w7e w7eVar = d8eVar.d;
        Object objG = w7eVar.q.g(i8e.N);
        if (objG == null) {
            objG = null;
        }
        s27 s27Var = (s27) objG;
        Object objG2 = w7eVar.q.g(i8e.J);
        int i = ((h5h) (objG2 != null ? objG2 : null)) != null ? 1 : 0;
        if (s27Var != null && s27Var.b) {
            i |= 4;
        }
        if (s27Var != null && s27Var.a) {
            i |= 2;
        }
        accessibilityEvent.setTextChangeTypes(accessibilityEvent.getTextChangeTypes() | i);
    }

    public static void e(Notification.Action.Builder builder, int i) {
        builder.setStyleHint(i);
    }
}
