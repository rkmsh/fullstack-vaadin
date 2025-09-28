package com.goodwill.dashboard.ui;

import com.goodwill.dashboard.components.HeroSection;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;

@Route("dashboard")
@PageTitle("Dashboard")
public class DashboardView extends VerticalLayout {
    DashboardView() {
        HeroSection hero = new HeroSection(
                "The application framework for modern Java",
                "Build production‑ready apps faster with batteries‑included patterns and integrations.");
        add(hero);
    }
}
