package defpackage;

import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;

/* JADX INFO: loaded from: classes2.dex */
public final class zs extends n4 {
    public final /* synthetic */ gt v;
    public final /* synthetic */ ci7 w;
    public final /* synthetic */ gt x;
    public final /* synthetic */ pz y;

    public zs(gt gtVar, ci7 ci7Var, gt gtVar2, pz pzVar) {
        this.v = gtVar;
        this.w = ci7Var;
        this.x = gtVar2;
        this.y = pzVar;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0049  */
    @Override // defpackage.n4
    public final void c(View view, b5 b5Var) {
        AccessibilityNodeInfo accessibilityNodeInfo = b5Var.a;
        this.q.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
        gt gtVar = this.v;
        pt ptVar = gtVar.Q;
        if (ptVar.s()) {
            accessibilityNodeInfo.setVisibleToUser(false);
        }
        ci7 ci7Var = this.w;
        ci7 ci7VarV = ci7Var.v();
        while (true) {
            if (ci7VarV == null) {
                ci7VarV = null;
                break;
            } else if (ci7VarV.Y.d(8)) {
                break;
            } else {
                ci7VarV = ci7VarV.v();
            }
        }
        Integer numValueOf = ci7VarV != null ? Integer.valueOf(ci7VarV.t) : null;
        if (numValueOf != null) {
            if (numValueOf.intValue() == gtVar.getSemanticsOwner().a().f) {
                numValueOf = -1;
            }
        } else {
            numValueOf = -1;
        }
        int iIntValue = numValueOf.intValue();
        b5Var.b = iIntValue;
        gt gtVar2 = this.x;
        accessibilityNodeInfo.setParent(gtVar2, iIntValue);
        int i = ci7Var.t;
        int iD = ptVar.S.d(i, -1);
        pz pzVar = this.y;
        if (iD != -1) {
            kz kzVarU0 = ick.u0(pzVar, iD);
            if (kzVarU0 != null) {
                accessibilityNodeInfo.setTraversalBefore(kzVarU0);
            } else {
                accessibilityNodeInfo.setTraversalBefore(gtVar2, iD);
            }
            gtVar.b(i, accessibilityNodeInfo, ptVar.U);
        }
        int iD2 = ptVar.T.d(i, -1);
        if (iD2 != -1) {
            kz kzVarU1 = ick.u0(pzVar, iD2);
            if (kzVarU1 != null) {
                accessibilityNodeInfo.setTraversalAfter(kzVarU1);
            } else {
                accessibilityNodeInfo.setTraversalAfter(gtVar2, iD2);
            }
            gtVar.b(i, accessibilityNodeInfo, ptVar.V);
        }
    }
}
