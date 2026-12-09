package defpackage;

import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class jaa extends qv5 {
    public static final int CLIENT_START_TIME_US_FIELD_NUMBER = 7;
    public static final int CUSTOM_ATTRIBUTES_FIELD_NUMBER = 12;
    private static final jaa DEFAULT_INSTANCE;
    public static final int HTTP_METHOD_FIELD_NUMBER = 2;
    public static final int HTTP_RESPONSE_CODE_FIELD_NUMBER = 5;
    public static final int NETWORK_CLIENT_ERROR_REASON_FIELD_NUMBER = 11;
    private static volatile s4b PARSER = null;
    public static final int PERF_SESSIONS_FIELD_NUMBER = 13;
    public static final int REQUEST_PAYLOAD_BYTES_FIELD_NUMBER = 3;
    public static final int RESPONSE_CONTENT_TYPE_FIELD_NUMBER = 6;
    public static final int RESPONSE_PAYLOAD_BYTES_FIELD_NUMBER = 4;
    public static final int TIME_TO_REQUEST_COMPLETED_US_FIELD_NUMBER = 8;
    public static final int TIME_TO_RESPONSE_COMPLETED_US_FIELD_NUMBER = 10;
    public static final int TIME_TO_RESPONSE_INITIATED_US_FIELD_NUMBER = 9;
    public static final int URL_FIELD_NUMBER = 1;
    private int bitField0_;
    private long clientStartTimeUs_;
    private int httpMethod_;
    private int httpResponseCode_;
    private int networkClientErrorReason_;
    private long requestPayloadBytes_;
    private long responsePayloadBytes_;
    private long timeToRequestCompletedUs_;
    private long timeToResponseCompletedUs_;
    private long timeToResponseInitiatedUs_;
    private jj8 customAttributes_ = jj8.t;
    private String url_ = "";
    private String responseContentType_ = "";
    private i67 perfSessions_ = zfc.w;

    static {
        jaa jaaVar = new jaa();
        DEFAULT_INSTANCE = jaaVar;
        qv5.p(jaa.class, jaaVar);
    }

    public static gaa M() {
        return (gaa) DEFAULT_INSTANCE.i();
    }

    public static jaa u() {
        return DEFAULT_INSTANCE;
    }

    public final long A() {
        return this.timeToRequestCompletedUs_;
    }

    public final long B() {
        return this.timeToResponseCompletedUs_;
    }

    public final long C() {
        return this.timeToResponseInitiatedUs_;
    }

    public final String D() {
        return this.url_;
    }

    public final boolean E() {
        return (this.bitField0_ & 128) != 0;
    }

    public final boolean F() {
        return (this.bitField0_ & 2) != 0;
    }

    public final boolean G() {
        return (this.bitField0_ & 32) != 0;
    }

    public final boolean H() {
        return (this.bitField0_ & 4) != 0;
    }

    public final boolean I() {
        return (this.bitField0_ & 8) != 0;
    }

    public final boolean J() {
        return (this.bitField0_ & 256) != 0;
    }

    public final boolean K() {
        return (this.bitField0_ & 1024) != 0;
    }

    public final boolean L() {
        return (this.bitField0_ & 512) != 0;
    }

    public final void N(long j) {
        this.bitField0_ |= 128;
        this.clientStartTimeUs_ = j;
    }

    public final void O(iaa iaaVar) {
        this.httpMethod_ = iaaVar.q;
        this.bitField0_ |= 2;
    }

    public final void P(int i) {
        this.bitField0_ |= 32;
        this.httpResponseCode_ = i;
    }

    public final void Q() {
        this.networkClientErrorReason_ = 1;
        this.bitField0_ |= 16;
    }

    public final void R(long j) {
        this.bitField0_ |= 4;
        this.requestPayloadBytes_ = j;
    }

    public final void S(String str) {
        Objects.requireNonNull(str);
        this.bitField0_ |= 64;
        this.responseContentType_ = str;
    }

    public final void T(long j) {
        this.bitField0_ |= 8;
        this.responsePayloadBytes_ = j;
    }

    public final void U(long j) {
        this.bitField0_ |= 256;
        this.timeToRequestCompletedUs_ = j;
    }

    public final void V(long j) {
        this.bitField0_ |= 1024;
        this.timeToResponseCompletedUs_ = j;
    }

    public final void W(long j) {
        this.bitField0_ |= 512;
        this.timeToResponseInitiatedUs_ = j;
    }

    public final void X(String str) {
        Objects.requireNonNull(str);
        this.bitField0_ |= 1;
        this.url_ = str;
    }

    @Override // defpackage.qv5
    public final Object j(int i) {
        s4b nv5Var;
        int iE = lra.E(i);
        if (iE == 0) {
            return (byte) 1;
        }
        if (iE == 2) {
            return new vxc(DEFAULT_INSTANCE, "\u0001\r\u0000\u0001\u0001\r\r\u0001\u0001\u0000\u0001ဈ\u0000\u0002᠌\u0001\u0003ဂ\u0002\u0004ဂ\u0003\u0005င\u0005\u0006ဈ\u0006\u0007ဂ\u0007\bဂ\b\tဂ\t\nဂ\n\u000b᠌\u0004\f2\r\u001b", new Object[]{"bitField0_", "url_", "httpMethod_", akd.J, "requestPayloadBytes_", "responsePayloadBytes_", "httpResponseCode_", "responseContentType_", "clientStartTimeUs_", "timeToRequestCompletedUs_", "timeToResponseInitiatedUs_", "timeToResponseCompletedUs_", "networkClientErrorReason_", ya6.F, "customAttributes_", haa.a, "perfSessions_", rbb.class});
        }
        if (iE == 3) {
            return new jaa();
        }
        if (iE == 4) {
            return new gaa(DEFAULT_INSTANCE);
        }
        if (iE == 5) {
            return DEFAULT_INSTANCE;
        }
        if (iE != 6) {
            throw null;
        }
        s4b s4bVar = PARSER;
        if (s4bVar != null) {
            return s4bVar;
        }
        synchronized (jaa.class) {
            nv5Var = PARSER;
            if (nv5Var == null) {
                nv5Var = new nv5(DEFAULT_INSTANCE);
                PARSER = nv5Var;
            }
        }
        return nv5Var;
    }

    public final void r(List list) {
        i67 i67VarC = this.perfSessions_;
        if (!((a3) i67VarC).q) {
            i67VarC = i67VarC.c(i67VarC.size() << 1);
            this.perfSessions_ = i67VarC;
        }
        kv5.g(list, i67VarC);
    }

    public final void s() {
        this.bitField0_ &= -65;
        this.responseContentType_ = DEFAULT_INSTANCE.responseContentType_;
    }

    public final long t() {
        return this.clientStartTimeUs_;
    }

    public final iaa v() {
        iaa iaaVar;
        int i = this.httpMethod_;
        iaa iaaVar2 = iaa.t;
        switch (i) {
            case 0:
                iaaVar = iaaVar2;
                break;
            case 1:
                iaaVar = iaa.u;
                break;
            case 2:
                iaaVar = iaa.v;
                break;
            case 3:
                iaaVar = iaa.w;
                break;
            case 4:
                iaaVar = iaa.x;
                break;
            case 5:
                iaaVar = iaa.y;
                break;
            case 6:
                iaaVar = iaa.z;
                break;
            case 7:
                iaaVar = iaa.A;
                break;
            case 8:
                iaaVar = iaa.B;
                break;
            case 9:
                iaaVar = iaa.C;
                break;
            default:
                iaaVar = null;
                break;
        }
        return iaaVar == null ? iaaVar2 : iaaVar;
    }

    public final int w() {
        return this.httpResponseCode_;
    }

    public final i67 x() {
        return this.perfSessions_;
    }

    public final long y() {
        return this.requestPayloadBytes_;
    }

    public final long z() {
        return this.responsePayloadBytes_;
    }
}
