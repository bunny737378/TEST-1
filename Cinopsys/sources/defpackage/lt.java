package defpackage;

import android.content.ClipDescription;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import com.cinopsys.movieshows.R;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class lt extends ehd {
    public final /* synthetic */ pt x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lt(pt ptVar) {
        super((byte) 2);
        this.x = ptVar;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:153:0x026c  */
    /* JADX WARN: Code duplicated, block: B:16:0x0055  */
    /* JADX WARN: Code duplicated, block: B:18:0x005b  */
    /* JADX WARN: Code duplicated, block: B:20:0x005f  */
    /* JADX WARN: Code duplicated, block: B:260:0x0431  */
    /* JADX WARN: Code duplicated, block: B:262:0x043c  */
    /* JADX WARN: Code duplicated, block: B:263:0x043e  */
    /* JADX WARN: Code duplicated, block: B:266:0x0443  */
    /* JADX WARN: Code duplicated, block: B:267:0x0445  */
    /* JADX WARN: Code duplicated, block: B:270:0x044b  */
    /* JADX WARN: Code duplicated, block: B:271:0x044d  */
    /* JADX WARN: Code duplicated, block: B:274:0x0453  */
    /* JADX WARN: Code duplicated, block: B:275:0x0455  */
    /* JADX WARN: Code duplicated, block: B:278:0x045b  */
    /* JADX WARN: Code duplicated, block: B:279:0x045d  */
    /* JADX WARN: Code duplicated, block: B:282:0x0463  */
    /* JADX WARN: Code duplicated, block: B:283:0x0465  */
    /* JADX WARN: Code duplicated, block: B:289:0x0470  */
    /* JADX WARN: Code duplicated, block: B:295:0x047b  */
    /* JADX WARN: Code duplicated, block: B:298:0x0480  */
    /* JADX WARN: Code duplicated, block: B:300:0x0488  */
    /* JADX WARN: Code duplicated, block: B:303:0x0493  */
    /* JADX WARN: Code duplicated, block: B:306:0x0498  */
    /* JADX WARN: Code duplicated, block: B:308:0x049c  */
    /* JADX WARN: Code duplicated, block: B:310:0x04a4  */
    /* JADX WARN: Code duplicated, block: B:311:0x04a6  */
    /* JADX WARN: Code duplicated, block: B:314:0x04ab  */
    /* JADX WARN: Code duplicated, block: B:317:0x04b1  */
    /* JADX WARN: Code duplicated, block: B:319:0x04b8  */
    /* JADX WARN: Code duplicated, block: B:321:0x04bd  */
    /* JADX WARN: Code duplicated, block: B:324:0x04c4  */
    /* JADX WARN: Code duplicated, block: B:326:0x04d6  */
    /* JADX WARN: Code duplicated, block: B:328:0x04f1  */
    /* JADX WARN: Code duplicated, block: B:331:0x04f6  */
    /* JADX WARN: Code duplicated, block: B:336:0x050f  */
    /* JADX WARN: Code duplicated, block: B:339:0x0518  */
    /* JADX WARN: Code duplicated, block: B:342:0x051d  */
    /* JADX WARN: Code duplicated, block: B:344:0x0527  */
    /* JADX WARN: Code duplicated, block: B:347:0x052c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:386:0x05ab  */
    /* JADX WARN: Code duplicated, block: B:389:0x05b7  */
    /* JADX WARN: Code duplicated, block: B:392:0x05bc A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:394:0x05c0  */
    /* JADX WARN: Code duplicated, block: B:395:0x05c5  */
    /* JADX WARN: Code duplicated, block: B:397:0x05ce A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:398:0x05d0  */
    /* JADX WARN: Code duplicated, block: B:401:0x05d7  */
    /* JADX WARN: Code duplicated, block: B:403:0x05df  */
    /* JADX WARN: Code duplicated, block: B:409:0x05fa  */
    /* JADX WARN: Code duplicated, block: B:411:0x05fe  */
    /* JADX WARN: Code duplicated, block: B:413:0x0606  */
    /* JADX WARN: Code duplicated, block: B:414:0x0608  */
    /* JADX WARN: Code duplicated, block: B:416:0x060c  */
    /* JADX WARN: Code duplicated, block: B:418:0x0612  */
    /* JADX WARN: Code duplicated, block: B:419:0x0614  */
    /* JADX WARN: Code duplicated, block: B:422:0x0619  */
    /* JADX WARN: Code duplicated, block: B:489:0x0702 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:490:0x0704  */
    /* JADX WARN: Code duplicated, block: B:492:0x0712  */
    /* JADX WARN: Code duplicated, block: B:493:0x0714  */
    /* JADX WARN: Code duplicated, block: B:496:0x0719  */
    /* JADX WARN: Code duplicated, block: B:498:0x071f  */
    /* JADX WARN: Code duplicated, block: B:501:0x072d  */
    /* JADX WARN: Code duplicated, block: B:505:0x0739  */
    /* JADX WARN: Code duplicated, block: B:519:0x0759  */
    /* JADX WARN: Code duplicated, block: B:528:0x07a5  */
    /* JADX WARN: Code duplicated, block: B:530:0x07a8  */
    /* JADX WARN: Code duplicated, block: B:532:0x07ae A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:533:0x07b0  */
    /* JADX WARN: Code duplicated, block: B:534:0x07b2  */
    /* JADX WARN: Code duplicated, block: B:537:0x07b9  */
    /* JADX WARN: Code duplicated, block: B:538:0x07be  */
    /* JADX WARN: Code duplicated, block: B:540:0x07c4  */
    /* JADX WARN: Code duplicated, block: B:542:0x07cd  */
    /* JADX WARN: Code duplicated, block: B:554:0x07ee A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:555:0x07f0  */
    /* JADX WARN: Code duplicated, block: B:556:0x07f2  */
    /* JADX WARN: Code duplicated, block: B:559:0x07f6  */
    /* JADX WARN: Code duplicated, block: B:560:0x07f8  */
    /* JADX WARN: Code duplicated, block: B:563:0x080c  */
    /* JADX WARN: Code duplicated, block: B:565:0x0810  */
    /* JADX WARN: Code duplicated, block: B:567:0x0820 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:569:0x0822  */
    /* JADX WARN: Code restructure failed: missing block: B:580:0x01ba, code lost:
    
        r1 = null;
     */
    @Override // defpackage.ehd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean A(int r24, int r25, android.os.Bundle r26) {
        /*
            Method dump skipped, instruction units count: 2198
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lt.A(int, int, android.os.Bundle):boolean");
    }

    @Override // defpackage.ehd
    public final void q(int i, b5 b5Var, String str, Bundle bundle) {
        this.x.f(i, b5Var, str, bundle);
    }

    /* JADX WARN: Code duplicated, block: B:210:0x039e  */
    /* JADX WARN: Code duplicated, block: B:22:0x007e  */
    /* JADX WARN: Code duplicated, block: B:352:0x05e2  */
    /* JADX WARN: Code duplicated, block: B:354:0x05e8  */
    /* JADX WARN: Code duplicated, block: B:363:0x0605  */
    /* JADX WARN: Code duplicated, block: B:365:0x060b  */
    /* JADX WARN: Code duplicated, block: B:367:0x0615  */
    /* JADX WARN: Code duplicated, block: B:369:0x061d  */
    /* JADX WARN: Code duplicated, block: B:371:0x0620  */
    /* JADX WARN: Code duplicated, block: B:570:0x0a79  */
    /* JADX WARN: Code duplicated, block: B:611:0x0602 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v17 */
    /* JADX WARN: Type inference failed for: r13v18, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r13v54 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // defpackage.ehd
    public final b5 r(int i) {
        gt gtVar;
        boolean z;
        int i2;
        boolean z2;
        d8e d8eVarL;
        ?? r13;
        int size;
        int size2;
        boolean z3;
        w7e w7eVar;
        gt gtVar2;
        b5 b5Var;
        ci7 ci7VarV;
        w7e w7eVarX;
        boolean zI;
        Object objG;
        w7e w7eVarX2;
        byte b;
        boolean zBooleanValue;
        byte b2;
        pt ptVar = this.x;
        gt gtVar3 = ptVar.v;
        if (gtVar3.getComposeViewContext().d().h().i != ds7.q) {
            ti tiVar = (ti) ptVar.o().b(i);
            if (tiVar != null) {
                d8e d8eVarB = tiVar.b();
                w7e w7eVarK = d8eVarB.k();
                w7e w7eVar2 = d8eVarB.d;
                ci7 ci7Var = d8eVarB.c;
                Object objG2 = w7eVarK.q.g(i8e.o);
                if (objG2 == null) {
                    objG2 = null;
                }
                boolean zI2 = e77.i(objG2, Boolean.TRUE);
                if (zI2) {
                    if (!(Build.VERSION.SDK_INT >= 34 ? u4.f(gtVar3.getComposeViewContext().l.a) : true)) {
                        b5Var = null;
                    }
                }
                AccessibilityNodeInfo accessibilityNodeInfoObtain = AccessibilityNodeInfo.obtain();
                b5 b5Var2 = new b5(accessibilityNodeInfoObtain);
                int i3 = Build.VERSION.SDK_INT;
                if (i3 >= 34) {
                    u4.g(accessibilityNodeInfoObtain, zI2);
                } else {
                    b5Var2.g(64, zI2);
                }
                if (i == -1) {
                    Object parentForAccessibility = gtVar3.getParentForAccessibility();
                    View view = parentForAccessibility instanceof View ? (View) parentForAccessibility : null;
                    b5Var2.b = -1;
                    accessibilityNodeInfoObtain.setParent(view);
                } else {
                    d8e d8eVarL2 = d8eVarB.l();
                    Integer numValueOf = d8eVarL2 != null ? Integer.valueOf(d8eVarL2.f) : null;
                    if (numValueOf == null) {
                        j17.d("semanticsNode " + i + " has null parent");
                        qp3.j();
                        return null;
                    }
                    int iIntValue = numValueOf.intValue();
                    if (iIntValue == gtVar3.getSemanticsOwner().a().f) {
                        iIntValue = -1;
                    }
                    b5Var2.b = iIntValue;
                    accessibilityNodeInfoObtain.setParent(gtVar3, iIntValue);
                }
                b5Var2.c = i;
                accessibilityNodeInfoObtain.setSource(gtVar3, i);
                accessibilityNodeInfoObtain.setBoundsInScreen(ptVar.g(tiVar));
                z2a z2aVar = pt.e0;
                j2g j2gVar = ptVar.J;
                Resources resources = gtVar3.getContext().getResources();
                ti tiVar2 = (ti) ptVar.o().b(i);
                boolean z4 = tiVar2 != null && tiVar2.c();
                b5Var2.h("android.view.View");
                y3a y3aVar = w7eVar2.q;
                if (y3aVar.c(i8e.H)) {
                    b5Var2.h("android.widget.EditText");
                }
                if (y3aVar.c(i8e.D)) {
                    b5Var2.h("android.widget.TextView");
                }
                Object objG3 = y3aVar.g(i8e.A);
                if (objG3 == null) {
                    objG3 = null;
                }
                hgd hgdVar = (hgd) objG3;
                if (hgdVar != null) {
                    byte b3 = hgdVar.a;
                    if (d8eVarB.n()) {
                        gtVar = gtVar3;
                        b2 = 4;
                        z = z4;
                    } else {
                        gtVar = gtVar3;
                        b2 = 4;
                        z = z4;
                        if (d8eVarB.i((4 & 1) != 0 ? !d8eVarB.b : false, (4 & 2) == 0).isEmpty()) {
                        }
                    }
                    if (b3 == b2) {
                        accessibilityNodeInfoObtain.getExtras().putCharSequence("AccessibilityNodeInfo.roleDescription", resources.getString(R.string.tab));
                    } else if (b3 == 2) {
                        accessibilityNodeInfoObtain.getExtras().putCharSequence("AccessibilityNodeInfo.roleDescription", resources.getString(R.string.switch_role));
                    } else {
                        String strF0 = ick.F0(b3);
                        if (b3 != 5 || bf3.N(d8eVarB) || w7eVar2.u) {
                            b5Var2.h(strF0);
                        }
                    }
                } else {
                    gtVar = gtVar3;
                    z = z4;
                }
                accessibilityNodeInfoObtain.setPackageName(gtVar.getContext().getPackageName());
                accessibilityNodeInfoObtain.setImportantForAccessibility(jn4.O(d8eVarB));
                boolean zF = i3 >= 34 ? u4.f(gtVar.getComposeViewContext().l.a) : true;
                Object objG4 = y3aVar.g(i8e.n);
                if (objG4 == null) {
                    objG4 = Boolean.FALSE;
                }
                boolean zBooleanValue2 = ((Boolean) objG4).booleanValue();
                boolean z5 = w7eVar2.u;
                List listI = d8eVarB.i((4 & 1) != 0 ? !d8eVarB.b : false, (4 & 2) == 0);
                int size3 = listI.size();
                if (zBooleanValue2 && z5 && size3 > 1) {
                    int size4 = listI.size();
                    d8e[] d8eVarArr = new d8e[size4];
                    for (int i4 = 0; i4 < size4; i4++) {
                        d8eVarArr[i4] = listI.get(i4);
                    }
                    Comparator[] comparatorArr = m8e.a;
                    jt jtVar = new jt();
                    if (size4 > 1) {
                        Arrays.sort(d8eVarArr, jtVar);
                    }
                    int i5 = 0;
                    int i6 = 0;
                    while (i5 < size3) {
                        d8e d8eVar = d8eVarArr[i5];
                        int i7 = i5;
                        int i8 = size3;
                        ti tiVar3 = (ti) ptVar.o().b(d8eVar.f);
                        if (tiVar3 != null && d8eVar.f != -1) {
                            ptVar.e(tiVar3, b5Var2, zF, i6);
                            i6++;
                        }
                        i5 = i7 + 1;
                        size3 = i8;
                    }
                } else {
                    int size5 = listI.size();
                    int i9 = 0;
                    int i10 = 0;
                    while (i9 < size5) {
                        d8e d8eVar2 = (d8e) listI.get(i9);
                        int i11 = size5;
                        List list = listI;
                        ti tiVar4 = (ti) ptVar.o().b(d8eVar2.f);
                        if (tiVar4 != null && d8eVar2.f != -1) {
                            ptVar.e(tiVar4, b5Var2, zF, i10);
                            i10++;
                        }
                        i9++;
                        size5 = i11;
                        listI = list;
                    }
                }
                int i12 = ptVar.B;
                AccessibilityNodeInfo accessibilityNodeInfo = b5Var2.a;
                if (i == i12) {
                    accessibilityNodeInfo.setAccessibilityFocused(true);
                    b5Var2.a(v4.d);
                } else {
                    accessibilityNodeInfo.setAccessibilityFocused(false);
                    b5Var2.a(v4.c);
                }
                ptVar.H(b5Var2, d8eVarB);
                k8e k8eVar = i8e.Q;
                if (y3aVar.c(k8eVar)) {
                    accessibilityNodeInfoObtain.setContentInvalid(true);
                    Object objG5 = y3aVar.g(k8eVar);
                    if (objG5 == null) {
                        objG5 = null;
                    }
                    accessibilityNodeInfoObtain.setError((CharSequence) objG5);
                }
                String strH = bf3.H(d8eVarB, resources);
                if (Build.VERSION.SDK_INT >= 30) {
                    w4.f(accessibilityNodeInfo, strH);
                } else {
                    accessibilityNodeInfo.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.STATE_DESCRIPTION_KEY", strH);
                }
                accessibilityNodeInfoObtain.setCheckable(bf3.G(d8eVarB));
                Object objG6 = y3aVar.g(i8e.M);
                if (objG6 == null) {
                    objG6 = null;
                }
                poh pohVar = (poh) objG6;
                if (pohVar != null) {
                    if (pohVar == poh.q) {
                        accessibilityNodeInfo.setChecked(true);
                    } else if (pohVar == poh.t) {
                        accessibilityNodeInfo.setChecked(false);
                    }
                }
                Object objG7 = y3aVar.g(i8e.L);
                if (objG7 == null) {
                    objG7 = null;
                }
                Boolean bool = (Boolean) objG7;
                if (bool != null) {
                    boolean zBooleanValue3 = bool.booleanValue();
                    if (hgdVar == null) {
                        i2 = 4;
                    } else {
                        i2 = 4;
                        if (hgdVar.a == 4) {
                            accessibilityNodeInfoObtain.setSelected(zBooleanValue3);
                        }
                    }
                    accessibilityNodeInfo.setChecked(zBooleanValue3);
                } else {
                    i2 = 4;
                }
                if (!w7eVar2.u || d8eVarB.i((4 & 1) != 0 ? !d8eVarB.b : false, (4 & 2) == 0).isEmpty()) {
                    Object objG8 = y3aVar.g(i8e.a);
                    if (objG8 == null) {
                        objG8 = null;
                    }
                    List list2 = (List) objG8;
                    accessibilityNodeInfoObtain.setContentDescription(list2 != null ? (String) ql2.M0(list2) : null);
                }
                Object objG9 = y3aVar.g(i8e.B);
                if (objG9 == null) {
                    objG9 = null;
                }
                String str = (String) objG9;
                if (str != null) {
                    d8e d8eVarL3 = d8eVarB;
                    while (true) {
                        if (d8eVarL3 == null) {
                            zBooleanValue = false;
                            break;
                        }
                        w7e w7eVar3 = d8eVarL3.d;
                        k8e k8eVar2 = d26.c;
                        if (w7eVar3.q.c(k8eVar2)) {
                            zBooleanValue = ((Boolean) w7eVar3.d(k8eVar2)).booleanValue();
                            break;
                        }
                        d8eVarL3 = d8eVarL3.l();
                    }
                    if (zBooleanValue) {
                        accessibilityNodeInfoObtain.setViewIdResourceName(str);
                    }
                }
                Object objG10 = y3aVar.g(i8e.v);
                if (objG10 == null) {
                    objG10 = null;
                }
                String str2 = (String) objG10;
                if (str2 != null) {
                    b5Var2.j(str2);
                }
                Object objG11 = y3aVar.g(i8e.h);
                if (objG11 == null) {
                    objG11 = null;
                }
                if (((woi) objG11) != null) {
                    b5Var2.i(true);
                }
                Object objG12 = y3aVar.g(i8e.i);
                if (objG12 == null) {
                    objG12 = null;
                }
                if (((woi) objG12) != null) {
                    b5Var2.m();
                }
                if (i != -1) {
                    int iD = ptVar.a0.d(d8eVarB.f, -1);
                    if (iD != -1) {
                        accessibilityNodeInfoObtain.setDrawingOrder(iD);
                    } else {
                        Log.w("AccessibilityDelegate", "Drawing order is not available, was AccessibilityNodeInfo requested for a child node before its parent?");
                    }
                }
                if (y3aVar.c(i8e.O)) {
                    Object objG13 = y3aVar.g(i8e.P);
                    if (objG13 == null) {
                        objG13 = null;
                    }
                    if (e77.i(objG13, Boolean.FALSE)) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                } else {
                    z2 = false;
                }
                accessibilityNodeInfoObtain.setPassword(z2);
                Object objG14 = y3aVar.g(i8e.S);
                if (objG14 == null) {
                    objG14 = null;
                }
                Boolean bool2 = Boolean.TRUE;
                accessibilityNodeInfoObtain.setEditable(e77.i(objG14, bool2));
                Object objG15 = y3aVar.g(i8e.T);
                if (objG15 == null) {
                    objG15 = null;
                }
                Integer num = (Integer) objG15;
                accessibilityNodeInfoObtain.setMaxTextLength(num != null ? num.intValue() : -1);
                accessibilityNodeInfoObtain.setEnabled(bf3.u(d8eVarB));
                k8e k8eVar3 = i8e.l;
                accessibilityNodeInfoObtain.setFocusable(y3aVar.c(k8eVar3));
                if (accessibilityNodeInfoObtain.isFocusable()) {
                    accessibilityNodeInfoObtain.setFocused(((Boolean) w7eVar2.d(k8eVar3)).booleanValue());
                    if (accessibilityNodeInfoObtain.isFocused()) {
                        accessibilityNodeInfo.addAction(2);
                        ptVar.C = i;
                    } else {
                        accessibilityNodeInfo.addAction(1);
                    }
                }
                accessibilityNodeInfo.setVisibleToUser((jn4.N(d8eVarB) || z) ? false : true);
                if (d8eVarB.n()) {
                    d8eVarL = d8eVarB.l();
                    d8eVarL.getClass();
                } else {
                    d8eVarL = d8eVarB;
                }
                if (d8eVarL.m().j()) {
                    r13 = 0;
                    accessibilityNodeInfo.setVisibleToUser(false);
                } else {
                    r13 = 0;
                }
                Object objG16 = y3aVar.g(i8e.k);
                if (objG16 == null) {
                    objG16 = null;
                }
                d88 d88Var = (d88) objG16;
                if (d88Var != null) {
                    int iC = d88Var.c();
                    accessibilityNodeInfoObtain.setLiveRegion((d88.b(iC, r13) || !d88.b(iC, 1)) ? 1 : 2);
                }
                accessibilityNodeInfo.setClickable(r13);
                Object objG17 = y3aVar.g(u7e.b);
                if (objG17 == null) {
                    objG17 = null;
                }
                k4 k4Var = (k4) objG17;
                if (k4Var != null) {
                    Object objG18 = y3aVar.g(i8e.L);
                    if (objG18 == null) {
                        objG18 = null;
                    }
                    boolean zI3 = e77.i(objG18, bool2);
                    boolean z6 = hgdVar != null && ((b = hgdVar.a) == 4 || b == 3);
                    accessibilityNodeInfo.setClickable(!z6 || (z6 && !zI3));
                    if (bf3.u(d8eVarB) && accessibilityNodeInfoObtain.isClickable()) {
                        b5Var2.a(new v4(null, 16, k4Var.a, null));
                    }
                }
                accessibilityNodeInfo.setLongClickable(false);
                Object objG19 = y3aVar.g(u7e.c);
                if (objG19 == null) {
                    objG19 = null;
                }
                k4 k4Var2 = (k4) objG19;
                if (k4Var2 != null) {
                    accessibilityNodeInfo.setLongClickable(true);
                    if (bf3.u(d8eVarB)) {
                        b5Var2.a(new v4(null, 32, k4Var2.a, null));
                    }
                }
                Object objG20 = y3aVar.g(u7e.q);
                if (objG20 == null) {
                    objG20 = null;
                }
                k4 k4Var3 = (k4) objG20;
                if (k4Var3 != null) {
                    b5Var2.a(new v4(null, 16384, k4Var3.a, null));
                }
                if (bf3.u(d8eVarB)) {
                    Object objG21 = y3aVar.g(u7e.k);
                    if (objG21 == null) {
                        objG21 = null;
                    }
                    k4 k4Var4 = (k4) objG21;
                    if (k4Var4 != null) {
                        b5Var2.a(new v4(null, 2097152, k4Var4.a, null));
                    }
                    Object objG22 = y3aVar.g(u7e.p);
                    if (objG22 == null) {
                        objG22 = null;
                    }
                    k4 k4Var5 = (k4) objG22;
                    if (k4Var5 != null) {
                        b5Var2.a(new v4(null, android.R.id.accessibilityActionImeEnter, k4Var5.a, null));
                    }
                    Object objG23 = y3aVar.g(u7e.r);
                    if (objG23 == null) {
                        objG23 = null;
                    }
                    k4 k4Var6 = (k4) objG23;
                    if (k4Var6 != null) {
                        b5Var2.a(new v4(null, 65536, k4Var6.a, null));
                    }
                    Object objG24 = y3aVar.g(u7e.s);
                    if (objG24 == null) {
                        objG24 = null;
                    }
                    k4 k4Var7 = (k4) objG24;
                    if (k4Var7 != null && accessibilityNodeInfoObtain.isFocused()) {
                        ClipDescription primaryClipDescription = ((pe8) gtVar.getClipboardManager()).y().getPrimaryClipDescription();
                        if (primaryClipDescription != null ? primaryClipDescription.hasMimeType("text/*") : false) {
                            b5Var2.a(new v4(null, 32768, k4Var7.a, null));
                        }
                    }
                }
                String strP = pt.p(d8eVarB);
                if (strP != null && strP.length() != 0) {
                    accessibilityNodeInfoObtain.setTextSelection(ptVar.n(d8eVarB), ptVar.m(d8eVarB));
                    Object objG25 = y3aVar.g(u7e.j);
                    if (objG25 == null) {
                        objG25 = null;
                    }
                    k4 k4Var8 = (k4) objG25;
                    b5Var2.a(new v4(null, 131072, k4Var8 != null ? k4Var8.a : null, null));
                    accessibilityNodeInfo.addAction(256);
                    accessibilityNodeInfo.addAction(512);
                    accessibilityNodeInfo.setMovementGranularities(11);
                    Object objG26 = y3aVar.g(i8e.a);
                    if (objG26 == null) {
                        objG26 = null;
                    }
                    List list3 = (List) objG26;
                    if ((list3 == null || list3.isEmpty()) && y3aVar.c(u7e.a)) {
                        if (y3aVar.c(i8e.H)) {
                            Object objG27 = y3aVar.g(k8eVar3);
                            if (objG27 == null) {
                                objG27 = null;
                            }
                            if (e77.i(objG27, bool2)) {
                                ci7VarV = ci7Var.v();
                                while (true) {
                                    if (ci7VarV == null) {
                                        ci7VarV = null;
                                        break;
                                    }
                                    w7eVarX2 = ci7VarV.x();
                                    if (w7eVarX2 == null) {
                                    }
                                    ci7VarV = ci7VarV.v();
                                }
                                if (ci7VarV == null) {
                                    accessibilityNodeInfo.setMovementGranularities(accessibilityNodeInfoObtain.getMovementGranularities() | 20);
                                } else {
                                    w7eVarX = ci7VarV.x();
                                    if (w7eVarX != null) {
                                        objG = w7eVarX.q.g(i8e.l);
                                        if (objG == null) {
                                            objG = null;
                                        }
                                        zI = e77.i(objG, Boolean.TRUE);
                                    } else {
                                        zI = false;
                                    }
                                    if (zI) {
                                        accessibilityNodeInfo.setMovementGranularities(accessibilityNodeInfoObtain.getMovementGranularities() | 20);
                                    }
                                }
                            }
                        } else {
                            ci7VarV = ci7Var.v();
                            while (true) {
                                if (ci7VarV == null) {
                                    ci7VarV = null;
                                    break;
                                }
                                w7eVarX2 = ci7VarV.x();
                                if (w7eVarX2 == null && w7eVarX2.u) {
                                    if (w7eVarX2.q.c(i8e.H)) {
                                        break;
                                    }
                                }
                                ci7VarV = ci7VarV.v();
                            }
                            if (ci7VarV == null) {
                                accessibilityNodeInfo.setMovementGranularities(accessibilityNodeInfoObtain.getMovementGranularities() | 20);
                            } else {
                                w7eVarX = ci7VarV.x();
                                if (w7eVarX != null) {
                                    objG = w7eVarX.q.g(i8e.l);
                                    if (objG == null) {
                                        objG = null;
                                    }
                                    zI = e77.i(objG, Boolean.TRUE);
                                } else {
                                    zI = false;
                                }
                                if (zI) {
                                    accessibilityNodeInfo.setMovementGranularities(accessibilityNodeInfoObtain.getMovementGranularities() | 20);
                                }
                            }
                        }
                    }
                }
                int i13 = Build.VERSION.SDK_INT;
                if (i13 >= 26) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add("androidx.compose.ui.semantics.id");
                    CharSequence charSequenceE = b5Var2.e();
                    if (charSequenceE != null && charSequenceE.length() != 0 && y3aVar.c(u7e.a)) {
                        arrayList.add("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_KEY");
                    }
                    if (i13 >= 37 && kt.a(b5Var2, d8eVarB)) {
                        arrayList.add("android.view.accessibility.extra.DATA_RENDERING_INFO_KEY");
                    }
                    if (y3aVar.c(i8e.B)) {
                        arrayList.add("androidx.compose.ui.semantics.testTag");
                    }
                    if (y3aVar.c(i8e.V)) {
                        arrayList.add("androidx.compose.ui.semantics.shapeType");
                        arrayList.add("androidx.compose.ui.semantics.shapeRect");
                        arrayList.add("androidx.compose.ui.semantics.shapeCorners");
                        arrayList.add("androidx.compose.ui.semantics.shapeRegion");
                    }
                    b5Var2.f(arrayList);
                }
                Object objG28 = y3aVar.g(i8e.c);
                if (objG28 == null) {
                    objG28 = null;
                }
                a3c a3cVar = (a3c) objG28;
                if (a3cVar != null) {
                    float f = a3cVar.a;
                    ti2 ti2Var = a3cVar.b;
                    k8e k8eVar4 = u7e.i;
                    if (y3aVar.c(k8eVar4)) {
                        b5Var2.h("android.widget.SeekBar");
                    } else {
                        b5Var2.h("android.widget.ProgressBar");
                    }
                    if (a3cVar != a3c.d) {
                        accessibilityNodeInfo.setRangeInfo((AccessibilityNodeInfo.RangeInfo) vjk.A(Float.valueOf(ti2Var.a).floatValue(), Float.valueOf(ti2Var.b).floatValue(), f).q);
                    }
                    if (y3aVar.c(k8eVar4) && bf3.u(d8eVarB)) {
                        float f2 = ti2Var.b;
                        float f3 = ti2Var.a;
                        float fFloatValue = Float.valueOf(f2).floatValue();
                        float fFloatValue2 = Float.valueOf(f3).floatValue();
                        if (fFloatValue < fFloatValue2) {
                            fFloatValue = fFloatValue2;
                        }
                        if (f < fFloatValue) {
                            b5Var2.a(v4.e);
                        }
                        float fFloatValue3 = Float.valueOf(f3).floatValue();
                        float fFloatValue4 = Float.valueOf(ti2Var.b).floatValue();
                        if (fFloatValue3 > fFloatValue4) {
                            fFloatValue3 = fFloatValue4;
                        }
                        if (f > fFloatValue3) {
                            b5Var2.a(v4.f);
                        }
                    }
                }
                if (bf3.u(d8eVarB)) {
                    Object objG29 = w7eVar2.q.g(u7e.i);
                    if (objG29 == null) {
                        objG29 = null;
                    }
                    k4 k4Var9 = (k4) objG29;
                    if (k4Var9 != null) {
                        b5Var2.a(new v4(null, android.R.id.accessibilityActionSetProgress, k4Var9.a, null));
                    }
                }
                Object objG30 = d8eVarB.k().q.g(i8e.f);
                if (objG30 == null) {
                    objG30 = null;
                }
                zk2 zk2Var = (zk2) objG30;
                if (zk2Var != null) {
                    accessibilityNodeInfo.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(zk2Var.a, zk2Var.b, false, 0));
                } else {
                    ArrayList arrayList2 = new ArrayList();
                    Object objG31 = d8eVarB.k().q.g(i8e.e);
                    if (objG31 == null) {
                        objG31 = null;
                    }
                    if (objG31 != null) {
                        List listI2 = d8eVarB.i((4 & 1) != 0 ? !d8eVarB.b : false, (4 & 2) == 0);
                        int size6 = listI2.size();
                        for (int i14 = 0; i14 < size6; i14++) {
                            d8e d8eVar3 = (d8e) listI2.get(i14);
                            if (d8eVar3.k().q.c(i8e.L)) {
                                arrayList2.add(d8eVar3);
                            }
                        }
                    }
                    if (!arrayList2.isEmpty()) {
                        if (s06.q(arrayList2)) {
                            size2 = arrayList2.size();
                            size = 1;
                        } else {
                            size = arrayList2.size();
                            size2 = 1;
                        }
                        accessibilityNodeInfo.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(size, size2, false, 0));
                    }
                }
                s06.p0(b5Var2, d8eVarB);
                Object objG32 = y3aVar.g(i8e.w);
                if (objG32 == null) {
                    objG32 = null;
                }
                spd spdVar = (spd) objG32;
                Object objG33 = y3aVar.g(u7e.d);
                if (objG33 == null) {
                    objG33 = null;
                }
                k4 k4Var10 = (k4) objG33;
                if (spdVar != null && k4Var10 != null) {
                    Object objG34 = d8eVarB.k().q.g(i8e.f);
                    if (objG34 == null) {
                        objG34 = null;
                    }
                    if (objG34 == null) {
                        Object objG35 = d8eVarB.k().q.g(i8e.e);
                        if (objG35 == null) {
                            objG35 = null;
                        }
                        if (objG35 == null) {
                            b5Var2.h("android.widget.HorizontalScrollView");
                        }
                    }
                    if (((Number) spdVar.b.b()).floatValue() > 0.0f) {
                        accessibilityNodeInfo.setScrollable(true);
                    }
                    if (bf3.u(d8eVarB)) {
                        boolean zX = pt.x(spdVar);
                        eh7 eh7Var = eh7.t;
                        if (zX) {
                            b5Var2.a(v4.e);
                            b5Var2.a(ci7Var.S == eh7Var ? v4.h : v4.j);
                        }
                        if (pt.w(spdVar)) {
                            b5Var2.a(v4.f);
                            b5Var2.a(ci7Var.S == eh7Var ? v4.j : v4.h);
                        }
                    }
                }
                spd spdVar2 = (spd) ayc.G(w7eVar2, i8e.x);
                if (spdVar2 == null || k4Var10 == null) {
                    z3 = true;
                } else {
                    Object objG36 = d8eVarB.k().q.g(i8e.f);
                    if (objG36 == null) {
                        objG36 = null;
                    }
                    if (objG36 == null) {
                        Object objG37 = d8eVarB.k().q.g(i8e.e);
                        if (objG37 == null) {
                            objG37 = null;
                        }
                        if (objG37 == null) {
                            b5Var2.h("android.widget.ScrollView");
                        }
                    }
                    if (((Number) spdVar2.b.b()).floatValue() > 0.0f) {
                        z3 = true;
                        accessibilityNodeInfo.setScrollable(true);
                    } else {
                        z3 = true;
                    }
                    if (bf3.u(d8eVarB)) {
                        if (pt.x(spdVar2)) {
                            b5Var2.a(v4.e);
                            b5Var2.a(v4.i);
                        }
                        if (pt.w(spdVar2)) {
                            b5Var2.a(v4.f);
                            b5Var2.a(v4.g);
                        }
                    }
                }
                if (Build.VERSION.SDK_INT >= 29) {
                    i53.b(b5Var2, d8eVarB);
                }
                b5Var2.k((CharSequence) ayc.G(w7eVar2, i8e.d));
                if (bf3.u(d8eVarB)) {
                    k4 k4Var11 = (k4) ayc.G(w7eVar2, u7e.t);
                    if (k4Var11 != null) {
                        b5Var2.a(new v4(262144, k4Var11.a));
                    }
                    k4 k4Var12 = (k4) ayc.G(w7eVar2, u7e.u);
                    if (k4Var12 != null) {
                        b5Var2.a(new v4(524288, k4Var12.a));
                    }
                    k4 k4Var13 = (k4) ayc.G(w7eVar2, u7e.v);
                    if (k4Var13 != null) {
                        b5Var2.a(new v4(1048576, k4Var13.a));
                    }
                    k8e k8eVar5 = u7e.x;
                    if (y3aVar.c(k8eVar5)) {
                        List list4 = (List) w7eVar2.d(k8eVar5);
                        int size7 = list4.size();
                        int i15 = z2aVar.b;
                        if (size7 >= i15) {
                            ds.r(tb2.k(i15, "Can't have more than ", " custom actions for one widget"));
                            return null;
                        }
                        int i16 = 0;
                        j2g j2gVar2 = new j2g(0);
                        l3a l3aVarA = qka.a();
                        if (qt.c(j2gVar.u, i, j2gVar.q) < 0) {
                            z3 = false;
                        }
                        if (z3) {
                            l3a l3aVar = (l3a) k2g.x(j2gVar, i);
                            z2a z2aVar2 = new z2a();
                            int[] iArr = z2aVar.a;
                            for (int i17 = z2aVar.b; i16 < i17; i17 = i17) {
                                z2aVar2.a(iArr[i16]);
                                i16++;
                            }
                            ArrayList arrayList3 = new ArrayList();
                            int size8 = list4.size();
                            int i18 = 0;
                            while (i18 < size8) {
                                int i19 = size8;
                                ei3 ei3Var = (ei3) list4.get(i18);
                                l3aVar.getClass();
                                int i20 = i18;
                                if (l3aVar.d(ei3Var.b()) >= 0) {
                                    String strB = ei3Var.b();
                                    int iD2 = l3aVar.d(strB);
                                    if (iD2 < 0) {
                                        p7b.q0("There is no key " + ((Object) strB) + " in the map");
                                        throw null;
                                    }
                                    int i21 = l3aVar.c[iD2];
                                    j2gVar2.c(i21, ei3Var.b());
                                    l3aVarA.g(i21, ei3Var.b());
                                    int[] iArr2 = z2aVar2.a;
                                    int i22 = z2aVar2.b;
                                    int i23 = 0;
                                    while (true) {
                                        if (i23 >= i22) {
                                            i23 = -1;
                                            break;
                                        }
                                        int i24 = i22;
                                        if (i21 == iArr2[i23]) {
                                            break;
                                        }
                                        i23++;
                                        i22 = i24;
                                    }
                                    if (i23 >= 0) {
                                        z2aVar2.e(i23);
                                    }
                                    b5Var2.a(new v4(i21, ei3Var.b()));
                                } else {
                                    arrayList3.add(ei3Var);
                                }
                                i18 = i20 + 1;
                                size8 = i19;
                                l3aVar = l3aVar;
                                w7eVar2 = w7eVar2;
                            }
                            w7eVar = w7eVar2;
                            int size9 = arrayList3.size();
                            for (int i25 = 0; i25 < size9; i25++) {
                                ei3 ei3Var2 = (ei3) arrayList3.get(i25);
                                int iC2 = z2aVar2.c(i25);
                                j2gVar2.c(iC2, ei3Var2.b());
                                l3aVarA.g(iC2, ei3Var2.b());
                                b5Var2.a(new v4(iC2, ei3Var2.b()));
                            }
                        } else {
                            w7eVar = w7eVar2;
                            int size10 = list4.size();
                            for (int i26 = 0; i26 < size10; i26++) {
                                ei3 ei3Var3 = (ei3) list4.get(i26);
                                int iC3 = z2aVar.c(i26);
                                j2gVar2.c(iC3, ei3Var3.b());
                                l3aVarA.g(iC3, ei3Var3.b());
                                b5Var2.a(new v4(iC3, ei3Var3.b()));
                            }
                        }
                        ptVar.I.c(i, j2gVar2);
                        j2gVar.c(i, l3aVarA);
                    } else {
                        w7eVar = w7eVar2;
                    }
                } else {
                    w7eVar = w7eVar2;
                }
                b5Var2.l(bf3.M(d8eVarB, resources, z));
                int iD3 = ptVar.S.d(i, -1);
                if (iD3 != -1) {
                    pz androidViewsHandler$androidx_compose_ui_ui = gtVar.getAndroidViewsHandler$androidx_compose_ui_ui();
                    kz kzVarU0 = androidViewsHandler$androidx_compose_ui_ui != null ? ick.u0(androidViewsHandler$androidx_compose_ui_ui, iD3) : null;
                    if (kzVarU0 != null) {
                        accessibilityNodeInfo.setTraversalBefore(kzVarU0);
                        gtVar2 = gtVar;
                    } else {
                        gtVar2 = gtVar;
                        accessibilityNodeInfo.setTraversalBefore(gtVar2, iD3);
                    }
                    ptVar.f(i, b5Var2, ptVar.U, null);
                } else {
                    gtVar2 = gtVar;
                }
                int iD4 = ptVar.T.d(i, -1);
                if (iD4 != -1) {
                    pz androidViewsHandler$androidx_compose_ui_ui2 = gtVar2.getAndroidViewsHandler$androidx_compose_ui_ui();
                    kz kzVarU1 = androidViewsHandler$androidx_compose_ui_ui2 != null ? ick.u0(androidViewsHandler$androidx_compose_ui_ui2, iD4) : null;
                    if (kzVarU1 != null) {
                        accessibilityNodeInfo.setTraversalAfter(kzVarU1);
                        ptVar.f(i, b5Var2, ptVar.V, null);
                    }
                }
                String str3 = (String) ayc.G(w7eVar, d26.d);
                if (str3 != null) {
                    b5Var2.h(str3);
                }
                b5Var = b5Var2;
            } else if (ptVar.r()) {
                b5Var = null;
            } else {
                b5Var = new b5(AccessibilityNodeInfo.obtain());
            }
        } else if (ptVar.r()) {
            b5Var = null;
        } else {
            b5Var = new b5(AccessibilityNodeInfo.obtain());
        }
        if (ptVar.F) {
            if (i == ptVar.B) {
                ptVar.D = b5Var;
            }
            if (i == ptVar.C) {
                ptVar.E = b5Var;
            }
        }
        return b5Var;
    }

    @Override // defpackage.ehd
    public final b5 t(int i) {
        pt ptVar = this.x;
        if (i != 1) {
            if (i == 2) {
                return r(ptVar.B);
            }
            ds.i(bjb.C(i, "Unknown focus type: "));
            return null;
        }
        int i2 = ptVar.C;
        if (i2 == Integer.MIN_VALUE) {
            return null;
        }
        return r(i2);
    }
}
