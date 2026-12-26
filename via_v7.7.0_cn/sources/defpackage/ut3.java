package defpackage;

import android.accounts.Account;
import android.accounts.AccountManager;
import android.accounts.AuthenticatorException;
import android.accounts.OperationCanceledException;
import java.io.IOException;
import java.util.Calendar;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class ut3 extends v64 {
    public long c;
    public String d;
    public AccountManager e;
    public Boolean f;
    public long g;

    public ut3(p54 p54Var) {
        super(p54Var);
    }

    @Override // defpackage.v64
    public final boolean j() {
        Calendar calendar = Calendar.getInstance();
        this.c = ((long) (calendar.get(15) + calendar.get(16))) / 60000;
        Locale locale = Locale.getDefault();
        String language = locale.getLanguage();
        Locale locale2 = Locale.ENGLISH;
        this.d = language.toLowerCase(locale2) + "-" + locale.getCountry().toLowerCase(locale2);
        return false;
    }

    public final long o() {
        h();
        return this.g;
    }

    public final long p() {
        k();
        return this.c;
    }

    public final String q() {
        k();
        return this.d;
    }

    public final void r() {
        h();
        this.f = null;
        this.g = 0L;
    }

    public final boolean s() {
        h();
        long jA = this.a.a().a();
        if (jA - this.g > 86400000) {
            this.f = null;
        }
        Boolean bool = this.f;
        if (bool != null) {
            return bool.booleanValue();
        }
        if (q20.a(this.a.c(), "android.permission.GET_ACCOUNTS") != 0) {
            this.a.d().y().a("Permission error checking for dasher/unicorn accounts");
            this.g = jA;
            this.f = Boolean.FALSE;
            return false;
        }
        AccountManager accountManager = this.e;
        if (accountManager == null) {
            accountManager = AccountManager.get(this.a.c());
            this.e = accountManager;
        }
        try {
            Account[] result = accountManager.getAccountsByTypeAndFeatures("com.google", new String[]{"service_HOSTED"}, null, null).getResult();
            if (result != null && result.length > 0) {
                this.f = Boolean.TRUE;
                this.g = jA;
                return true;
            }
            Account[] result2 = this.e.getAccountsByTypeAndFeatures("com.google", new String[]{"service_uca"}, null, null).getResult();
            if (result2 != null && result2.length > 0) {
                this.f = Boolean.TRUE;
                this.g = jA;
                return true;
            }
            this.g = jA;
            this.f = Boolean.FALSE;
            return false;
        } catch (AuthenticatorException e) {
            e = e;
            this.a.d().t().b("Exception checking account types", e);
        } catch (OperationCanceledException e2) {
            e = e2;
            this.a.d().t().b("Exception checking account types", e);
        } catch (IOException e3) {
            e = e3;
            this.a.d().t().b("Exception checking account types", e);
        }
    }
}
