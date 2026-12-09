package defpackage;

import android.content.ClipDescription;
import android.content.IntentSender;
import android.graphics.drawable.Drawable;
import java.util.Collection;
import java.util.Date;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class tof implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;

    public /* synthetic */ tof(tof tofVar, kne kneVar) {
        this.q = (byte) 15;
        this.t = tofVar;
    }

    /* JADX WARN: Code duplicated, block: B:90:0x0345  */
    @Override // defpackage.gt5
    public final Object j(Object obj) throws JSONException {
        char c;
        long j;
        Boolean boolB;
        byte b = this.q;
        char c2 = ' ';
        long j2 = 4294967295L;
        boolean z = true;
        woi woiVar = woi.a;
        Object obj2 = this.t;
        switch (b) {
            case 0:
                kad kadVar = (kad) obj;
                kadVar.getClass();
                kadVar.h = edg.v0(kadVar.a.c(g6f.Companion.serializer(), (g6f) obj2));
                return woiVar;
            case 1:
                kad kadVar2 = (kad) obj;
                kadVar2.getClass();
                kadVar2.h = edg.v0(kadVar2.a.c(l3f.Companion.serializer(), (l3f) obj2));
                return woiVar;
            case 2:
                return Integer.valueOf(((zuf) obj2).b(v7h.J(((ut9) obj).e)));
            case 3:
                return Boolean.valueOf(e77.i(((f35) obj).a, (wxf) obj2));
            case 4:
                z0g z0gVar = (z0g) obj;
                z0gVar.getClass();
                return z0g.a(z0gVar, false, false, null, false, ((d0g) obj2).c, 44);
            case 5:
                l8e l8eVar = (l8e) obj;
                l8eVar.getClass();
                j8e.j(l8eVar, ((hw5) obj2).d);
                return woiVar;
            case 6:
                dcg dcgVar = (dcg) obj2;
                String str = (String) obj;
                str.getClass();
                n5g n5gVar = dcgVar.d;
                n5gVar.n(null, ccg.a((ccg) n5gVar.getValue(), str, null, null, null, null, null, false, false, false, null, 766));
                n5g n5gVar2 = dcgVar.f;
                n5gVar2.getClass();
                n5gVar2.n(null, str);
                dcgVar.g(str);
                return woiVar;
            case 7:
                String str2 = (String) obj;
                Object obj3 = ((JSONObject) obj2).get(str2);
                obj3.getClass();
                JSONObject jSONObject = (JSONObject) obj3;
                String string = jSONObject.getString("key");
                string.getClass();
                return new k3b(str2, new beg(q6e.G(string), v7h.Y("value", jSONObject), new Date(jSONObject.getLong("set_time")), jSONObject.getBoolean("is_synced")));
            case 8:
                ujc ujcVar = (ujc) obj;
                ujcVar.getClass();
                ((pp5) obj2).g(ujcVar, Boolean.FALSE, mp4.q);
                return woiVar;
            case 9:
                l8e l8eVar2 = (l8e) obj;
                l8eVar2.getClass();
                j8e.v(l8eVar2, (b40) obj2);
                return woiVar;
            case 10:
                ((Float) obj).getClass();
                return Float.valueOf(((w04) obj2).y0(56.0f));
            case 11:
                IntentSender intentSender = (IntentSender) obj;
                intentSender.getClass();
                ((ti8) obj2).P(new q57(intentSender, null, 0, 0), null);
                return woiVar;
            case 12:
                return new cf4((((((((ao1) obj2).c() * (((Integer) obj).intValue() + 1)) + 0.0f) / 3.0f) + 0.0f) - 26.0f) + 0.0f);
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                Drawable drawable = (Drawable) obj2;
                ph4 ph4Var = (ph4) obj;
                my1 my1VarH = ph4Var.E0().H();
                drawable.setBounds(0, 0, (int) Float.intBitsToFloat((int) (ph4Var.i() >> 32)), (int) Float.intBitsToFloat((int) (ph4Var.i() & 4294967295L)));
                drawable.draw(gs.c(my1VarH));
                return woiVar;
            case 14:
                ((gt5) obj).j((nzg) obj2);
                return woiVar;
            case 15:
                tof tofVar = (tof) obj2;
                uhi uhiVar = (uhi) obj;
                if (uhiVar instanceof oi) {
                    tofVar.j(((oi) uhiVar).G);
                    return Boolean.TRUE;
                }
                ds.r("TextContextMenuDataNode.TraverseKey key must only be attached to instances of TextContextMenuDataNode.");
                return null;
            case 16:
                w0h w0hVar = (w0h) obj2;
                dh7 dh7Var = (dh7) obj;
                b1d b1dVar = (b1d) w0hVar.M.x.getValue();
                if (b1dVar == null) {
                    b1dVar = b1d.e;
                }
                dh7 dh7VarF = w0hVar.K.f();
                if (dh7VarF != null) {
                    return u6e.q0(b1dVar, dh7VarF, dh7Var);
                }
                m17.d("Required value was null.");
                qp3.j();
                return null;
            case 17:
                ClipDescription clipDescription = ((hf4) obj).a.getClipDescription();
                Iterable<yh9> iterable = (Iterable) ((b1h) obj2).b();
                if ((iterable instanceof Collection) && ((Collection) iterable).isEmpty()) {
                    z = false;
                } else {
                    for (yh9 yh9Var : iterable) {
                        if (e77.i(yh9Var, yh9.c) || (clipDescription != null && clipDescription.hasMimeType(yh9Var.a))) {
                        }
                    }
                    z = false;
                }
                return Boolean.valueOf(z);
            case 18:
                CharSequence charSequence = (CharSequence) obj2;
                l8e l8eVar3 = (l8e) obj;
                b40 b40Var = charSequence instanceof b40 ? (b40) charSequence : null;
                if (b40Var == null) {
                    b40Var = new b40(charSequence.toString());
                }
                j8e.v(l8eVar3, b40Var);
                return woiVar;
            case 19:
                r2h r2hVar = (r2h) obj2;
                float fFloatValue = ((Float) obj).floatValue();
                b4b b4bVar = r2hVar.a;
                float fH = b4bVar.h() + fFloatValue;
                b4b b4bVar2 = r2hVar.b;
                if (fH > b4bVar2.h()) {
                    fFloatValue = b4bVar2.h() - b4bVar.h();
                } else if (fH < 0.0f) {
                    fFloatValue = -b4bVar.h();
                }
                b4bVar.i(b4bVar.h() + fFloatValue);
                return Float.valueOf(fFloatValue);
            case 20:
                a5h a5hVar = (a5h) obj2;
                a40 a40Var = (a40) obj;
                x30 x30Var = (x30) a40Var.a;
                if (x30Var instanceof ov7) {
                    ov7 ov7Var = (ov7) x30Var;
                    if (ov7Var.c == null) {
                        return a40.a(a40Var, new ov7(ov7Var.b, a5hVar, ov7Var.d), 0, 0, 14);
                    }
                }
                if (!(x30Var instanceof nv7)) {
                    return a40Var;
                }
                nv7 nv7Var = (nv7) x30Var;
                return nv7Var.c == null ? a40.a(a40Var, new nv7(nv7Var.b, a5hVar, nv7Var.d), 0, 0, 14) : a40Var;
            case 21:
                o7h o7hVar = (o7h) obj2;
                ei7 ei7Var = (ei7) obj;
                ei7Var.getClass();
                j56 j56Var = (j56) o7hVar.b.getValue();
                ew ewVar = o7hVar.g;
                byte b2 = 3;
                if (j56Var != null) {
                    ei7Var.A(d26.O(ei7Var.i()), new x86(ei7Var, b2), j56Var);
                    qt.t(ei7Var, j56Var);
                } else {
                    ei7Var.a();
                }
                rt6 rt6Var = (rt6) o7hVar.c.getValue();
                if (rt6Var != null) {
                    float fHypot = (float) Math.hypot(Float.intBitsToFloat((int) (o7hVar.e >> 32)), Float.intBitsToFloat((int) (o7hVar.e & 4294967295L)));
                    oy1 oy1Var = ei7Var.q;
                    float[] fArr = {(float) Math.hypot(Float.intBitsToFloat((int) (oy1Var.i() >> 32)) - Float.intBitsToFloat((int) (o7hVar.e >> 32)), Float.intBitsToFloat((int) (o7hVar.e & 4294967295L))), (float) Math.hypot(Float.intBitsToFloat((int) (o7hVar.e >> 32)), Float.intBitsToFloat((int) (oy1Var.i() & 4294967295L)) - Float.intBitsToFloat((int) (o7hVar.e & 4294967295L))), (float) Math.hypot(Float.intBitsToFloat((int) (oy1Var.i() >> 32)) - Float.intBitsToFloat((int) (o7hVar.e >> 32)), Float.intBitsToFloat((int) (oy1Var.i() & 4294967295L)) - Float.intBitsToFloat((int) (o7hVar.e & 4294967295L)))};
                    for (int i = 0; i < 3; i++) {
                        fHypot = Math.max(fHypot, fArr[i]);
                    }
                    ewVar.m();
                    ew.a(ewVar, qgl.f(((Number) o7hVar.d.d()).floatValue() * fHypot, o7hVar.e));
                    ai2 ai2Var = oy1Var.t;
                    long jO = ai2Var.O();
                    ai2Var.H().j();
                    try {
                        ((p26) ai2Var.t).g(ewVar, 0);
                        ph4.C(ei7Var, rt6Var, 0L, null, 62);
                    } finally {
                        lra.v(ai2Var, jO);
                    }
                }
                return woiVar;
            case 22:
                mlc mlcVar = (mlc) obj2;
                ph4 ph4Var2 = (ph4) obj;
                ph4Var2.getClass();
                float fIntBitsToFloat = Float.intBitsToFloat((int) (ph4Var2.i() >> 32));
                int i2 = mlcVar.a;
                float f = fIntBitsToFloat / (i2 + 8);
                ew ewVarA = hw.a();
                for (int i3 = 0; i3 < i2; i3++) {
                    int i4 = 0;
                    while (i4 < i2) {
                        if (((Boolean) mlcVar.b.get((i3 * i2) + i4)).booleanValue()) {
                            c = c2;
                            j = j2;
                            ew.c(ewVarA, qgl.g((((long) Float.floatToRawIntBits((i4 + 4) * f)) << c2) | (((long) Float.floatToRawIntBits((i3 + 4) * f)) & j2), (((long) Float.floatToRawIntBits(f)) << c) | (((long) Float.floatToRawIntBits(f)) & j)));
                        } else {
                            c = c2;
                            j = j2;
                        }
                        i4++;
                        c2 = c;
                        j2 = j;
                    }
                }
                ph4.d1(ph4Var2, ewVarA, -67253754721730560L, 0.0f, null, 60);
                return woiVar;
            case 23:
                jhh jhhVar = (jhh) obj2;
                if (((Throwable) obj) != null) {
                    jhhVar.q.set(false);
                }
                return woiVar;
            case 24:
                ooh oohVar = (ooh) obj2;
                dc5 dc5Var = (dc5) obj;
                if (!oohVar.N || (boolB = ((yu) dc5Var).b()) == null) {
                    z = false;
                } else {
                    oohVar.f0.j(boolB);
                }
                return Boolean.valueOf(z);
            case 25:
                kad kadVar3 = (kad) obj;
                kadVar3.getClass();
                kadVar3.h = edg.v0(kadVar3.a.c(bei.Companion.serializer(), (bei) obj2));
                return woiVar;
            case 26:
                kad kadVar4 = (kad) obj;
                kadVar4.getClass();
                kadVar4.h = edg.v0(kadVar4.a.c(b8i.Companion.serializer(), (b8i) obj2));
                return woiVar;
            case 27:
                kad kadVar5 = (kad) obj;
                kadVar5.getClass();
                kadVar5.h = edg.v0(kadVar5.a.c(s7i.Companion.serializer(), (s7i) obj2));
                return woiVar;
            case 28:
                kad kadVar6 = (kad) obj;
                kadVar6.getClass();
                kadVar6.h = edg.v0(kadVar6.a.c(b0d.Companion.serializer(), (b0d) obj2));
                return woiVar;
            default:
                kad kadVar7 = (kad) obj;
                kadVar7.getClass();
                kadVar7.h = edg.v0(kadVar7.a.c(x45.Companion.serializer(), (x45) obj2));
                return woiVar;
        }
    }

    public /* synthetic */ tof(Object obj, byte b) {
        this.q = b;
        this.t = obj;
    }
}
