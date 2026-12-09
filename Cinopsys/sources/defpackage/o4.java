package defpackage;

import android.app.ActivityOptions;
import android.app.PendingIntent;
import android.graphics.ColorSpace;
import android.graphics.RectF;
import android.os.Build;
import android.os.CancellationSignal;
import android.text.GraphemeClusterSegmentFinder;
import android.text.Layout;
import android.util.Log;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;
import android.view.accessibility.AccessibilityEvent;
import android.view.inputmethod.CursorAnchorInfo;
import android.view.inputmethod.DeleteGesture;
import android.view.inputmethod.DeleteRangeGesture;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.HandwritingGesture;
import android.view.inputmethod.InsertGesture;
import android.view.inputmethod.JoinOrSplitGesture;
import android.view.inputmethod.PreviewableHandwritingGesture;
import android.view.inputmethod.RemoveSpaceGesture;
import android.view.inputmethod.SelectGesture;
import android.view.inputmethod.SelectRangeGesture;
import android.widget.TextView;

/* JADX INFO: loaded from: classes2.dex */
public abstract class o4 {
    public static final void a(CursorAnchorInfo.Builder builder, u4h u4hVar, b1d b1dVar) {
        if (b1dVar.j()) {
            return;
        }
        q1a q1aVar = u4hVar.b;
        int i = q1aVar.f - 1;
        if (i < 0) {
            i = 0;
        }
        int iU = zsk.u(q1aVar.e(b1dVar.b), 0, i);
        int iU2 = zsk.u(q1aVar.e(b1dVar.d), 0, i);
        if (iU > iU2) {
            return;
        }
        while (true) {
            builder.addVisibleLineBounds(u4hVar.h(iU), q1aVar.f(iU), u4hVar.i(iU), q1aVar.b(iU));
            if (iU == iU2) {
                return;
            } else {
                iU++;
            }
        }
    }

    public static final void b(CursorAnchorInfo.Builder builder, u4h u4hVar, b1d b1dVar) {
        if (b1dVar.j()) {
            return;
        }
        q1a q1aVar = u4hVar.b;
        int i = q1aVar.f - 1;
        if (i < 0) {
            i = 0;
        }
        int iU = zsk.u(q1aVar.e(b1dVar.b), 0, i);
        int iU2 = zsk.u(q1aVar.e(b1dVar.d), 0, i);
        if (iU > iU2) {
            return;
        }
        while (true) {
            builder.addVisibleLineBounds(u4hVar.h(iU), q1aVar.f(iU), u4hVar.i(iU), q1aVar.b(iU));
            if (iU == iU2) {
                return;
            } else {
                iU++;
            }
        }
    }

    public static int c(egi egiVar, HandwritingGesture handwritingGesture) {
        y3h y3hVar = egiVar.a;
        uq3 uq3Var = egiVar.b;
        y3hVar.b.a().r();
        q0h q0hVar = y3hVar.b;
        q0hVar.B = null;
        egiVar.o(q0hVar);
        y3hVar.b(uq3Var, true, l1h.q);
        y3hVar.f(true);
        y3hVar.e(y3hVar.b.w);
        String fallbackText = handwritingGesture.getFallbackText();
        if (fallbackText == null) {
            return 3;
        }
        egi.k(egiVar, fallbackText, false, false, 28);
        return 5;
    }

    public static int d(HandwritingGesture handwritingGesture, njc njcVar) {
        String fallbackText = handwritingGesture.getFallbackText();
        if (fallbackText == null) {
            return 3;
        }
        njcVar.j(new dv2(fallbackText, 1));
        return 5;
    }

    public static float e(VelocityTracker velocityTracker, int i) {
        return velocityTracker.getAxisVelocity(i);
    }

    public static int[] f(s4h s4hVar, RectF rectF, int i, final f6 f6Var) {
        return s4hVar.f.getRangeForRect(rectF, i == 1 ? new v50(new oj8(s4hVar.f.getText(), s4hVar.j(), (byte) 29)) : new GraphemeClusterSegmentFinder(s4hVar.f.getText(), s4hVar.a), new Layout.TextInclusionStrategy() { // from class: kv
            @Override // android.text.Layout.TextInclusionStrategy
            public final boolean isSegmentInside(RectF rectF2, RectF rectF3) {
                return ((Boolean) f6Var.p(rectF2, rectF3)).booleanValue();
            }
        });
    }

    public static float g(ViewConfiguration viewConfiguration) {
        return viewConfiguration.getScaledHandwritingGestureLineMargin();
    }

    public static float h(ViewConfiguration viewConfiguration) {
        return viewConfiguration.getScaledHandwritingSlop();
    }

    public static int i(ViewConfiguration viewConfiguration, int i, int i2, int i3) {
        return viewConfiguration.getScaledMaximumFlingVelocity(i, i2, i3);
    }

    public static int j(ViewConfiguration viewConfiguration, int i, int i2, int i3) {
        return viewConfiguration.getScaledMinimumFlingVelocity(i, i2, i3);
    }

    public static void k(egi egiVar, long j, int i) {
        boolean zD = h5h.d(j);
        l1h l1hVar = l1h.q;
        if (zD) {
            y3h y3hVar = egiVar.a;
            uq3 uq3Var = egiVar.b;
            y3hVar.b.a().r();
            q0h q0hVar = y3hVar.b;
            q0hVar.B = null;
            egiVar.o(q0hVar);
            y3hVar.b(uq3Var, true, l1hVar);
            y3hVar.f(true);
            y3hVar.e(y3hVar.b.w);
            return;
        }
        long jH = egiVar.h(j);
        y3h y3hVar2 = egiVar.a;
        uq3 uq3Var2 = egiVar.b;
        y3hVar2.b.a().r();
        q0h q0hVar2 = y3hVar2.b;
        int i2 = (int) (jH >> 32);
        int i3 = (int) (jH & 4294967295L);
        l42 l42Var = q0hVar2.u;
        if (i2 >= i3) {
            ds.i(bjb.i(i2, i3, "Do not set reversed or empty range: ", " > "));
            return;
        }
        q0hVar2.B = new k3b(new g4h(i), new h5h(ual.c(zsk.u(i2, 0, l42Var.length()), zsk.u(i3, 0, l42Var.length()))));
        y3hVar2.b(uq3Var2, true, l1hVar);
        y3hVar2.f(true);
        y3hVar2.e(y3hVar2.b.w);
    }

    public static final ColorSpace l(en2 en2Var) {
        float[] fArr = in2.a;
        if (e77.i(en2Var, in2.v)) {
            return ColorSpace.get(ColorSpace.Named.BT2020_HLG);
        }
        if (e77.i(en2Var, in2.w)) {
            return ColorSpace.get(ColorSpace.Named.BT2020_PQ);
        }
        return null;
    }

    public static void m(long j, b40 b40Var, boolean z, njc njcVar) {
        if (z) {
            j = cs4.x(j, b40Var);
        }
        int i = (int) (4294967295L & j);
        njcVar.j(new k76(new gm4[]{new bce(i, i), new n04(h5h.e(j), 0)}));
    }

    public static int n(eq7 eq7Var, HandwritingGesture handwritingGesture, z2h z2hVar, fzi fziVar, njc njcVar) {
        int i;
        v4h v4hVarE;
        v4h v4hVarE2;
        b40 b40Var = eq7Var.j;
        if (b40Var == null) {
            return 3;
        }
        v4h v4hVarE3 = eq7Var.e();
        if (!b40Var.equals(v4hVarE3 != null ? v4hVarE3.a.a.a : null)) {
            return 3;
        }
        if (handwritingGesture instanceof SelectGesture) {
            SelectGesture selectGesture = (SelectGesture) handwritingGesture;
            long jO = cs4.O(eq7Var, n7b.g0(selectGesture.getSelectionArea()), selectGesture.getGranularity() == 1 ? 1 : 0);
            if (h5h.d(jO)) {
                return d(selectGesture, njcVar);
            }
            njcVar.j(new bce((int) (jO >> 32), (int) (jO & 4294967295L)));
            if (z2hVar != null) {
                z2hVar.e(true);
                return 1;
            }
        } else {
            if (handwritingGesture instanceof DeleteGesture) {
                DeleteGesture deleteGesture = (DeleteGesture) handwritingGesture;
                int i2 = deleteGesture.getGranularity() != 1 ? 0 : 1;
                long jO2 = cs4.O(eq7Var, n7b.g0(deleteGesture.getDeletionArea()), i2);
                if (h5h.d(jO2)) {
                    return d(deleteGesture, njcVar);
                }
                m(jO2, b40Var, i2 == 1, njcVar);
                return 1;
            }
            if (!(handwritingGesture instanceof SelectRangeGesture)) {
                if (handwritingGesture instanceof DeleteRangeGesture) {
                    DeleteRangeGesture deleteRangeGesture = (DeleteRangeGesture) handwritingGesture;
                    int i3 = deleteRangeGesture.getGranularity() != 1 ? 0 : 1;
                    long jQ = cs4.Q(eq7Var, n7b.g0(deleteRangeGesture.getDeletionStartArea()), n7b.g0(deleteRangeGesture.getDeletionEndArea()), i3);
                    if (h5h.d(jQ)) {
                        return d(deleteRangeGesture, njcVar);
                    }
                    m(jQ, b40Var, i3 == 1, njcVar);
                    return 1;
                }
                if (handwritingGesture instanceof JoinOrSplitGesture) {
                    JoinOrSplitGesture joinOrSplitGesture = (JoinOrSplitGesture) handwritingGesture;
                    if (fziVar == null) {
                        return d(joinOrSplitGesture, njcVar);
                    }
                    long jI0 = cs4.i0(joinOrSplitGesture.getJoinOrSplitPoint());
                    v4h v4hVarE4 = eq7Var.e();
                    int iM = v4hVarE4 != null ? cs4.M(v4hVarE4.a.b, jI0, eq7Var.d(), fziVar) : -1;
                    if (iM == -1 || ((v4hVarE2 = eq7Var.e()) != null && cs4.T(v4hVarE2.a, iM))) {
                        return d(joinOrSplitGesture, njcVar);
                    }
                    long jB0 = cs4.b0(b40Var, iM);
                    if (!h5h.d(jB0)) {
                        m(jB0, b40Var, false, njcVar);
                        return 1;
                    }
                    int i4 = (int) (jB0 >> 32);
                    njcVar.j(new k76(new gm4[]{new bce(i4, i4), new dv2(" ", 1)}));
                    return 1;
                }
                if (handwritingGesture instanceof InsertGesture) {
                    InsertGesture insertGesture = (InsertGesture) handwritingGesture;
                    if (fziVar == null) {
                        return d(insertGesture, njcVar);
                    }
                    long jI1 = cs4.i0(insertGesture.getInsertionPoint());
                    v4h v4hVarE5 = eq7Var.e();
                    int iM2 = v4hVarE5 != null ? cs4.M(v4hVarE5.a.b, jI1, eq7Var.d(), fziVar) : -1;
                    if (iM2 == -1 || ((v4hVarE = eq7Var.e()) != null && cs4.T(v4hVarE.a, iM2))) {
                        return d(insertGesture, njcVar);
                    }
                    njcVar.j(new k76(new gm4[]{new bce(iM2, iM2), new dv2(insertGesture.getTextToInsert(), 1)}));
                    return 1;
                }
                if (!(handwritingGesture instanceof RemoveSpaceGesture)) {
                    return 2;
                }
                RemoveSpaceGesture removeSpaceGesture = (RemoveSpaceGesture) handwritingGesture;
                v4h v4hVarE6 = eq7Var.e();
                long jN = cs4.N(v4hVarE6 != null ? v4hVarE6.a : null, cs4.i0(removeSpaceGesture.getStartPoint()), cs4.i0(removeSpaceGesture.getEndPoint()), eq7Var.d(), fziVar);
                if (h5h.d(jN)) {
                    return d(removeSpaceGesture, njcVar);
                }
                m1d m1dVar = new m1d();
                m1dVar.q = -1;
                m1d m1dVar2 = new m1d();
                m1dVar2.q = -1;
                String strF = new z1d("\\s+").f(ual.f0(jN, b40Var), new j76(m1dVar, m1dVar2, (byte) 0));
                int i5 = m1dVar.q;
                if (i5 == -1 || (i = m1dVar2.q) == -1) {
                    return d(removeSpaceGesture, njcVar);
                }
                int i6 = (int) (jN >> 32);
                njcVar.j(new k76(new gm4[]{new bce(i6 + i5, i6 + i), new dv2(strF.substring(i5, strF.length() - (h5h.e(jN) - m1dVar2.q)), 1)}));
                return 1;
            }
            SelectRangeGesture selectRangeGesture = (SelectRangeGesture) handwritingGesture;
            long jQ2 = cs4.Q(eq7Var, n7b.g0(selectRangeGesture.getSelectionStartArea()), n7b.g0(selectRangeGesture.getSelectionEndArea()), selectRangeGesture.getGranularity() == 1 ? 1 : 0);
            if (h5h.d(jQ2)) {
                return d(selectRangeGesture, njcVar);
            }
            njcVar.j(new bce((int) (jQ2 >> 32), (int) (jQ2 & 4294967295L)));
            if (z2hVar != null) {
                z2hVar.e(true);
            }
        }
        return 1;
    }

    public static int o(egi egiVar, HandwritingGesture handwritingGesture, w4h w4hVar, b1h b1hVar, fzi fziVar) {
        int i;
        u4h u4hVarD;
        int i2;
        if (handwritingGesture instanceof SelectGesture) {
            SelectGesture selectGesture = (SelectGesture) handwritingGesture;
            long jP = cs4.P(w4hVar, n7b.g0(selectGesture.getSelectionArea()), selectGesture.getGranularity() == 1 ? 1 : 0);
            if (h5h.d(jP)) {
                return c(egiVar, selectGesture);
            }
            egiVar.m(jP);
            if (b1hVar != null) {
                b1hVar.b();
                return 1;
            }
        } else {
            if (handwritingGesture instanceof DeleteGesture) {
                DeleteGesture deleteGesture = (DeleteGesture) handwritingGesture;
                i2 = deleteGesture.getGranularity() == 1 ? 1 : 0;
                long jP2 = cs4.P(w4hVar, n7b.g0(deleteGesture.getDeletionArea()), i2);
                if (h5h.d(jP2)) {
                    return c(egiVar, deleteGesture);
                }
                if (i2 == 1) {
                    jP2 = cs4.x(jP2, egiVar.f());
                }
                egi.l(egiVar, "", jP2, false, false, 28);
                return 1;
            }
            if (!(handwritingGesture instanceof SelectRangeGesture)) {
                if (handwritingGesture instanceof DeleteRangeGesture) {
                    DeleteRangeGesture deleteRangeGesture = (DeleteRangeGesture) handwritingGesture;
                    i2 = deleteRangeGesture.getGranularity() == 1 ? 1 : 0;
                    long jR = cs4.R(w4hVar, n7b.g0(deleteRangeGesture.getDeletionStartArea()), n7b.g0(deleteRangeGesture.getDeletionEndArea()), i2);
                    if (h5h.d(jR)) {
                        return c(egiVar, deleteRangeGesture);
                    }
                    if (i2 == 1) {
                        jR = cs4.x(jR, egiVar.f());
                    }
                    egi.l(egiVar, "", jR, false, false, 28);
                    return 1;
                }
                if (handwritingGesture instanceof JoinOrSplitGesture) {
                    JoinOrSplitGesture joinOrSplitGesture = (JoinOrSplitGesture) handwritingGesture;
                    if (egiVar.d() != egiVar.a.c()) {
                        return 3;
                    }
                    long jI0 = cs4.i0(joinOrSplitGesture.getJoinOrSplitPoint());
                    u4h u4hVarD2 = w4hVar.d();
                    int iM = u4hVarD2 != null ? cs4.M(u4hVarD2.b, jI0, w4hVar.f(), fziVar) : -1;
                    if (iM == -1 || ((u4hVarD = w4hVar.d()) != null && cs4.T(u4hVarD, iM))) {
                        return c(egiVar, joinOrSplitGesture);
                    }
                    long jB0 = cs4.b0(egiVar.f(), iM);
                    if (h5h.d(jB0)) {
                        egi.l(egiVar, " ", jB0, false, false, 28);
                        return 1;
                    }
                    egi.l(egiVar, "", jB0, false, false, 28);
                    return 1;
                }
                if (handwritingGesture instanceof InsertGesture) {
                    InsertGesture insertGesture = (InsertGesture) handwritingGesture;
                    long jI1 = cs4.i0(insertGesture.getInsertionPoint());
                    u4h u4hVarD3 = w4hVar.d();
                    int iM2 = u4hVarD3 != null ? cs4.M(u4hVarD3.b, jI1, w4hVar.f(), fziVar) : -1;
                    if (iM2 == -1) {
                        return c(egiVar, insertGesture);
                    }
                    egi.l(egiVar, insertGesture.getTextToInsert(), ual.c(iM2, iM2), false, false, 28);
                    return 1;
                }
                if (!(handwritingGesture instanceof RemoveSpaceGesture)) {
                    return 2;
                }
                RemoveSpaceGesture removeSpaceGesture = (RemoveSpaceGesture) handwritingGesture;
                long jN = cs4.N(w4hVar.d(), cs4.i0(removeSpaceGesture.getStartPoint()), cs4.i0(removeSpaceGesture.getEndPoint()), w4hVar.f(), fziVar);
                if (h5h.d(jN)) {
                    return c(egiVar, removeSpaceGesture);
                }
                m1d m1dVar = new m1d();
                m1dVar.q = -1;
                m1d m1dVar2 = new m1d();
                m1dVar2.q = -1;
                String strF = new z1d("\\s+").f(ual.f0(jN, egiVar.f()), new j76(m1dVar, m1dVar2, (byte) 1));
                int i3 = m1dVar.q;
                if (i3 == -1 || (i = m1dVar2.q) == -1) {
                    return c(egiVar, removeSpaceGesture);
                }
                int i4 = (int) (jN >> 32);
                egi.l(egiVar, strF.substring(m1dVar.q, strF.length() - (h5h.e(jN) - m1dVar2.q)), ual.c(i3 + i4, i4 + i), false, false, 28);
                return 1;
            }
            SelectRangeGesture selectRangeGesture = (SelectRangeGesture) handwritingGesture;
            long jR2 = cs4.R(w4hVar, n7b.g0(selectRangeGesture.getSelectionStartArea()), n7b.g0(selectRangeGesture.getSelectionEndArea()), selectRangeGesture.getGranularity() == 1 ? 1 : 0);
            if (h5h.d(jR2)) {
                return c(egiVar, selectRangeGesture);
            }
            egiVar.m(jR2);
            if (b1hVar != null) {
                b1hVar.b();
            }
        }
        return 1;
    }

    public static boolean p(eq7 eq7Var, PreviewableHandwritingGesture previewableHandwritingGesture, z2h z2hVar, CancellationSignal cancellationSignal) {
        b40 b40Var = eq7Var.j;
        if (b40Var != null) {
            v4h v4hVarE = eq7Var.e();
            if (b40Var.equals(v4hVarE != null ? v4hVarE.a.a.a : null)) {
                boolean z = previewableHandwritingGesture instanceof SelectGesture;
                c76 c76Var = c76.q;
                byte b = 1;
                if (z) {
                    SelectGesture selectGesture = (SelectGesture) previewableHandwritingGesture;
                    if (z2hVar != null) {
                        long jO = cs4.O(eq7Var, n7b.g0(selectGesture.getSelectionArea()), selectGesture.getGranularity() != 1 ? 0 : 1);
                        eq7 eq7Var2 = z2hVar.d;
                        if (eq7Var2 != null) {
                            eq7Var2.g(jO);
                        }
                        eq7 eq7Var3 = z2hVar.d;
                        if (eq7Var3 != null) {
                            eq7Var3.f(h5h.b);
                        }
                        if (!h5h.d(jO)) {
                            z2hVar.u(false);
                            z2hVar.r(c76Var);
                        }
                    }
                } else if (previewableHandwritingGesture instanceof DeleteGesture) {
                    DeleteGesture deleteGesture = (DeleteGesture) previewableHandwritingGesture;
                    if (z2hVar != null) {
                        long jO2 = cs4.O(eq7Var, n7b.g0(deleteGesture.getDeletionArea()), deleteGesture.getGranularity() != 1 ? 0 : 1);
                        eq7 eq7Var4 = z2hVar.d;
                        if (eq7Var4 != null) {
                            eq7Var4.f(jO2);
                        }
                        eq7 eq7Var5 = z2hVar.d;
                        if (eq7Var5 != null) {
                            eq7Var5.g(h5h.b);
                        }
                        if (!h5h.d(jO2)) {
                            z2hVar.u(false);
                            z2hVar.r(c76Var);
                        }
                    }
                } else if (previewableHandwritingGesture instanceof SelectRangeGesture) {
                    SelectRangeGesture selectRangeGesture = (SelectRangeGesture) previewableHandwritingGesture;
                    if (z2hVar != null) {
                        long jQ = cs4.Q(eq7Var, n7b.g0(selectRangeGesture.getSelectionStartArea()), n7b.g0(selectRangeGesture.getSelectionEndArea()), selectRangeGesture.getGranularity() != 1 ? 0 : 1);
                        eq7 eq7Var6 = z2hVar.d;
                        if (eq7Var6 != null) {
                            eq7Var6.g(jQ);
                        }
                        eq7 eq7Var7 = z2hVar.d;
                        if (eq7Var7 != null) {
                            eq7Var7.f(h5h.b);
                        }
                        if (!h5h.d(jQ)) {
                            z2hVar.u(false);
                            z2hVar.r(c76Var);
                        }
                    }
                } else if (previewableHandwritingGesture instanceof DeleteRangeGesture) {
                    DeleteRangeGesture deleteRangeGesture = (DeleteRangeGesture) previewableHandwritingGesture;
                    if (z2hVar != null) {
                        long jQ2 = cs4.Q(eq7Var, n7b.g0(deleteRangeGesture.getDeletionStartArea()), n7b.g0(deleteRangeGesture.getDeletionEndArea()), deleteRangeGesture.getGranularity() != 1 ? 0 : 1);
                        eq7 eq7Var8 = z2hVar.d;
                        if (eq7Var8 != null) {
                            eq7Var8.f(jQ2);
                        }
                        eq7 eq7Var9 = z2hVar.d;
                        if (eq7Var9 != null) {
                            eq7Var9.g(h5h.b);
                        }
                        if (!h5h.d(jQ2)) {
                            z2hVar.u(false);
                            z2hVar.r(c76Var);
                        }
                    }
                }
                if (cancellationSignal != null) {
                    cancellationSignal.setOnCancelListener(new q03(z2hVar, b));
                }
                return true;
            }
        }
        return false;
    }

    public static boolean q(egi egiVar, PreviewableHandwritingGesture previewableHandwritingGesture, w4h w4hVar, CancellationSignal cancellationSignal) {
        if (previewableHandwritingGesture instanceof SelectGesture) {
            SelectGesture selectGesture = (SelectGesture) previewableHandwritingGesture;
            k(egiVar, cs4.P(w4hVar, n7b.g0(selectGesture.getSelectionArea()), selectGesture.getGranularity() != 1 ? 0 : 1), 0);
        } else if (previewableHandwritingGesture instanceof DeleteGesture) {
            DeleteGesture deleteGesture = (DeleteGesture) previewableHandwritingGesture;
            k(egiVar, cs4.P(w4hVar, n7b.g0(deleteGesture.getDeletionArea()), deleteGesture.getGranularity() == 1 ? 1 : 0), 1);
        } else if (previewableHandwritingGesture instanceof SelectRangeGesture) {
            SelectRangeGesture selectRangeGesture = (SelectRangeGesture) previewableHandwritingGesture;
            k(egiVar, cs4.R(w4hVar, n7b.g0(selectRangeGesture.getSelectionStartArea()), n7b.g0(selectRangeGesture.getSelectionEndArea()), selectRangeGesture.getGranularity() != 1 ? 0 : 1), 0);
        } else {
            if (!(previewableHandwritingGesture instanceof DeleteRangeGesture)) {
                return false;
            }
            DeleteRangeGesture deleteRangeGesture = (DeleteRangeGesture) previewableHandwritingGesture;
            k(egiVar, cs4.R(w4hVar, n7b.g0(deleteRangeGesture.getDeletionStartArea()), n7b.g0(deleteRangeGesture.getDeletionEndArea()), deleteRangeGesture.getGranularity() == 1 ? 1 : 0), 1);
        }
        if (cancellationSignal != null) {
            cancellationSignal.setOnCancelListener(new q03(egiVar, (byte) 2));
        }
        return true;
    }

    public static void r(PendingIntent pendingIntent) {
        try {
            ActivityOptions activityOptionsMakeBasic = ActivityOptions.makeBasic();
            if (Build.VERSION.SDK_INT >= 36) {
                activityOptionsMakeBasic.setPendingIntentBackgroundActivityStartMode(4);
            } else {
                activityOptionsMakeBasic.setPendingIntentBackgroundActivityStartMode(1);
            }
            pendingIntent.send(activityOptionsMakeBasic.toBundle());
        } catch (PendingIntent.CanceledException e) {
            Log.e("TextClassification", "error sending pendingIntent: " + pendingIntent + " error: " + e);
        }
    }

    public static void s(AccessibilityEvent accessibilityEvent, boolean z) {
        accessibilityEvent.setAccessibilityDataSensitive(z);
    }

    public static void t(EditorInfo editorInfo) {
        editorInfo.setSupportedHandwritingGestures(bn1.O(SelectGesture.class, DeleteGesture.class, SelectRangeGesture.class, DeleteRangeGesture.class, JoinOrSplitGesture.class, InsertGesture.class, RemoveSpaceGesture.class));
        editorInfo.setSupportedHandwritingGesturePreviews(ze0.f1(new Class[]{SelectGesture.class, DeleteGesture.class, SelectRangeGesture.class, DeleteRangeGesture.class}));
    }

    public static void u(TextView textView, int i, float f) {
        textView.setLineHeight(i, f);
    }

    public static void v(ActivityOptions activityOptions) {
        activityOptions.setShareIdentityEnabled(false);
    }
}
