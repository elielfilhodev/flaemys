package com.flaemysport.portfolio.config;

import com.flaemysport.portfolio.domain.ProjectStatus;
import com.flaemysport.portfolio.domain.Role;
import com.flaemysport.portfolio.entity.AdminUser;
import com.flaemysport.portfolio.entity.Artwork;
import com.flaemysport.portfolio.entity.Project;
import com.flaemysport.portfolio.entity.SiteProfile;
import com.flaemysport.portfolio.repository.AdminUserRepository;
import com.flaemysport.portfolio.repository.ArtworkRepository;
import com.flaemysport.portfolio.repository.ProjectRepository;
import com.flaemysport.portfolio.repository.SiteProfileRepository;
import com.flaemysport.portfolio.service.SiteProfileService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Configuration
public class DataInitializer {

    private static final Logger log = LoggerFactory.getLogger(DataInitializer.class);

    @Bean
    CommandLineRunner seed(
            AdminUserRepository adminUserRepository,
            SiteProfileRepository siteProfileRepository,
            ProjectRepository projectRepository,
            ArtworkRepository artworkRepository,
            PasswordEncoder passwordEncoder
    ) {
        return args -> {
            if (adminUserRepository.count() == 0) {
                AdminUser admin = AdminUser.builder()
                        .username("admin")
                        .passwordHash(passwordEncoder.encode("changeme"))
                        .role(Role.ADMIN)
                        .build();
                adminUserRepository.save(admin);
                log.warn("Usuário admin criado: admin / changeme — altere em produção");
            }

            if (siteProfileRepository.count() == 0) {
                Map<String, String> social = new LinkedHashMap<>();
                social.put("github", "https://github.com");
                social.put("linkedin", "https://linkedin.com");
                SiteProfile profile = SiteProfile.builder()
                        .id(SiteProfileService.PROFILE_ID)
                        .name("Alex Creator")
                        .headline("Full Stack Engineer · Digital Artist · Splash Arts")
                        .bio("Construo produtos web performáticos e crio ilustrações digitais com foco em narrativa visual e identidade forte. "
                                + "Este conteúdo vem do painel /creator — personalize nome, bio e links.")
                        .avatarUrl("")
                        .heroBannerUrl("")
                        .socialLinks(social)
                        .skills(List.of("Java & Spring", "Next.js & React", "TypeScript", "PostgreSQL", "UI/UX", "Digital Painting", "Blender"))
                        .build();
                siteProfileRepository.save(profile);
            }

            if (projectRepository.count() == 0) {
                projectRepository.save(Project.builder()
                        .title("Portfolio Premium Stack")
                        .slug("portfolio-premium-stack")
                        .shortDescription("Next.js + Spring Boot + Vercel Blob com painel administrativo real.")
                        .fullDescription("Arquitetura em camadas, JWT, CRUD completo e upload de mídia. "
                                + "Performance e SEO foram prioridade desde o primeiro commit.")
                        .coverImageUrl("")
                        .galleryImages(List.of())
                        .technologies(List.of("Next.js", "Spring Boot", "Tailwind", "Framer Motion"))
                        .category("Full Stack")
                        .repositoryUrl("")
                        .liveUrl("")
                        .featured(true)
                        .status(ProjectStatus.PUBLISHED)
                        .build());
                projectRepository.save(Project.builder()
                        .title("Design System Interno")
                        .slug("design-system-interno")
                        .shortDescription("Componentes reutilizáveis e tokens para produtos consistentes.")
                        .fullDescription("Biblioteca de UI com foco em acessibilidade, temas escuros e microinterações leves.")
                        .coverImageUrl("")
                        .galleryImages(List.of())
                        .technologies(List.of("React", "Storybook", "Figma"))
                        .category("Frontend")
                        .repositoryUrl("")
                        .liveUrl("")
                        .featured(false)
                        .status(ProjectStatus.PUBLISHED)
                        .build());
            }

            if (artworkRepository.count() == 0) {
                artworkRepository.save(Artwork.builder()
                        .title("Estudo de luz — personagem")
                        .slug("estudo-luz-personagem")
                        .description("Exploração de iluminação cinematográfica e paleta complementar.")
                        .imageUrl("")
                        .category("Estudos")
                        .tags(List.of("lighting", "character", "study"))
                        .featured(true)
                        .build());
                artworkRepository.save(Artwork.builder()
                        .title("Splash concept — arena futurista")
                        .slug("splash-arena-futurista")
                        .description("Composição widescreen para key visual de projeto fictício.")
                        .imageUrl("")
                        .category("Splash Arts")
                        .tags(List.of("environment", "sci-fi"))
                        .featured(true)
                        .build());
            }
        };
    }
}
